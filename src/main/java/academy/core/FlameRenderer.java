package academy.core;

import academy.config.FlameConfig;
import academy.variations.VariationFunction;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class FlameRenderer {

    private final FlameConfig config;
    private static final Logger LOGGER = LoggerFactory.getLogger(FlameRenderer.class);

    public FlameRenderer(FlameConfig config){
        this.config = config;
    }

    public BufferedImage render(){
        LOGGER.info(
            """
            FlameConfig:
              size = {}x{}
              iterations = {}
              threads = {}
              seed = {}
              symmetry = {}
              gammaCorrection = {}
              gamma = {}
              affineTransforms = {}
              variations = {}
              output = {}
            """,
            config.size().width(),
            config.size().height(),
            config.iterationCount(),
            config.threads(),
            config.seed(),
            config.symmetryLevel(),
            config.gammaCorrection(),
            config.gamma(),
            config.transforms().size(),
            config.functions().stream()
                .map(VariationFunction::grtName)
                .toList(),
            config.outputPath()
        );
        return MultiThreadRender();
    }

    private BufferedImage MultiThreadRender(){
        int width = config.size().width();
        int height = config.size().width();
        int threads = config.threads();
        int iterations = config.iterationCount();
        int symmetry = Math.max(1, config.symmetryLevel());
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        List<Future<Result>> results = new ArrayList<>();
        int part = iterations / threads;
        for(int t = 0; t < threads; t++){
            long seed = (long) (config.seed() + t * 1000);
            Worker worker = new Worker(part, width, height, symmetry, seed, config.transforms(), config.functions());
            results.add(pool.submit(worker));
        }
        pool.shutdown();
        double[][] bright = new double[width][height];
        double[][] rSum = new double[width][height];
        double[][] gSum = new double[width][height];
        double[][] bSum = new double[width][height];
        int completed = 0;
        int total = results.size();
        try{
            for(Future<Result> f: results){
                Result b = f.get();
                mergeBuffers(bright, rSum, gSum, bSum, b);
                completed++;
                int percent = completed * 100 / total;
                LOGGER.info("Прогресс: {}% ({}/{})", percent, completed, total);
            }
        } catch (Exception e){
            LOGGER.error("Рендеринг не удался из-за ошибки рабочего процесса", e);
            throw new RuntimeException("ошибка в потоках");
        }
        LOGGER.info("Процесс выполнился успешно");
        return finalizeImage(bright, rSum, gSum, bSum);
    }
    private void mergeBuffers(double[][] bright, double[][] rSum, double[][] gSum, double[][] bSum, Result r) {
        for (int x = 0; x < bright.length; x++) {
            for (int y = 0; y < bright[0].length; y++) {
                bright[x][y] += r.getBrightness()[x][y];
                rSum[x][y] += r.getRsum()[x][y];
                gSum[x][y] += r.getGsum()[x][y];
                bSum[x][y] += r.getBsum()[x][y];
            }
        }
    }
    private BufferedImage finalizeImage(double[][] bright, double[][] rSum, double[][] gSum, double[][] bSum){
        int width = bright.length;
        int height = bright[0].length;
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        double gamma = config.gamma();
        boolean useGamma = config.gammaCorrection();
        double max = 0;
        for (double[] col : bright)
            for (double v : col)
                if (v > max) max = v;
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                double v = bright[x][y] / max;
                v = Math.log(1 + 12 * v) / Math.log(13);
                if (useGamma) v = Math.pow(v, 1.0 / gamma);
                double r = rSum[x][y];
                double g = gSum[x][y];
                double b = bSum[x][y];
                if (bright[x][y] > 0) {
                    r /= bright[x][y];
                    g /= bright[x][y];
                    b /= bright[x][y];
                }
                r = Math.min(255, Math.max(0, r * v));
                g = Math.min(255, Math.max(0, g * v));
                b = Math.min(255, Math.max(0, b * v));
                int rgb = ((int) r << 16) | ((int) g << 8) | (int) b;
                image.setRGB(x, y, rgb);
            }
        }
        return image;
    }
}
