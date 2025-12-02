package academy;

import academy.variations.VariationFunction;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FlameRenderer {

    private final FlameConfig config;
    private final Random random;

    public FlameRenderer(FlameConfig config){
        this.config = config;
        this.random = new Random((long) config.seed());
    }

    public BufferedImage render(){
        if(config.threads()<= 1) {
            return SingleThreadRender();
        } else {
            return MultiThreadRender();
        }
    }

    private BufferedImage SingleThreadRender(){
        int width = config.width();
        int height = config.height();
        int iterations = config.iterationCount();
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        double buff[][] = new double[width][height];
        List<AffineTransform> transforms = config.transforms();
        List<VariationFunction> variations = config.functions();
        double x = 0.0;
        double y = 0.0;
        int warmup = 20;
        for(int i = 0; i < iterations; i++){
            int tInd = random.nextInt(transforms.size());
            int fInd = random.nextInt(variations.size());
            AffineTransform t = transforms.get(tInd);
            VariationFunction f = variations.get(fInd);
            double[] xy1 = t.apply(x, y);
            double[] xy2 = f.apply(xy1[0], xy1[1]);
            x = xy2[0];
            y = xy2[1];
            if(i > warmup){
                int px = (int) ((x + 1.0) * width / 2);
                int py = (int) ((y + 1.0) * height / 2);
                if (px >= 0 && px < width && py >= 0 && py < height) {
                    buff[px][py] += 1.0;
                }
            }
        }
        double gamma = config.gamma();
        boolean useGamma = config.gammaCorrection();
        double max= 0;
        for(double[] col: buff){
            for(double v: col){
                if(v > max) max= v;
            }
        }
        for(int pX = 0; pX < width; pX++){
            for(int pY = 0; pY < height; pY++){
                double v = buff[pX][pY]/max;
                if(useGamma){
                    v = Math.pow(v, 1.0 / gamma);
                }
                int rgb = (int) (v * 255);
                int color = (rgb << 16) | (rgb << 8) | rgb;
                image.setRGB(pX, pY, color);
            }
        }


        return image;
    }
    private BufferedImage MultiThreadRender(){
        int width = config.width();
        int height = config.height();
        int threads = config.threads();
        int iterations = config.iterationCount();
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        List<Future<double[][]>> results = new ArrayList<>();
        int part = iterations / threads;
        for(int t = 0; t < threads; t++){
            long seed = (long) (config.seed() + t * 1234);
            Worker worker = new Worker(part, width, height, seed, config.transforms(), config.functions());
            results.add(pool.submit(worker));
        }
        pool.shutdown();
        double[][] buff = new double[width][height];
        try{
            for(Future<double[][]> f: results){
                double[][] b = f.get();
                mergeBuffers(buff, b);
            }
        } catch (Exception e){
            throw new RuntimeException("ошибка "); //todo
        }
        return finalizeImage(buff);
    }
    private void mergeBuffers(double[][] target, double[][] part) {
        for (int x = 0; x < target.length; x++) {
            for (int y = 0; y < target[0].length; y++) {
                target[x][y] += part[x][y];
            }
        }
    }
    private BufferedImage finalizeImage(double[][] buff){
        int width = buff.length;
        int height = buff[0].length;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        double gamma = config.gamma();
        boolean useGamma = config.gammaCorrection();
        double max= 0;
        for(double[] col: buff){
            for(double v: col){
                if(v > max) max= v;
            }
        }
        for(int pX = 0; pX < width; pX++){
            for(int pY = 0; pY < height; pY++){
                double v = buff[pX][pY]/max;
                if(useGamma){
                    v = Math.pow(v, 1.0 / gamma);
                }
                int rgb = (int) (v * 255);
                int color = (rgb << 16) | (rgb << 8) | rgb;
                image.setRGB(pX, pY, color);
            }
        }


        return image;
    }
}
