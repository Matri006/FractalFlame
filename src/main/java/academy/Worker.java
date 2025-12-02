package academy;

import academy.variations.VariationFunction;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;

public class Worker implements Callable<double[][]> {
    private final int iterations;
    private final int width;
    private final int height;
    private final Random random;
    private final List<AffineTransform> transforms;
    private final List<VariationFunction> functions;

    public Worker(int iterations, int width, int height, long seed, List<AffineTransform> transforms, List<VariationFunction> functions){
        this.iterations = iterations;
        this.width = width;
        this.height = height;
        this.transforms = transforms;
        this.functions = functions;
        random = new Random(seed);

    }
    @Override
    public double[][] call() throws Exception {
        double buff[][] = new double[width][height];
        double x = 0.0;
        double y = 0.0;
        int warmup = 20;
        for(int i = 0; i < iterations; i++){
            int tInd = random.nextInt(transforms.size());
            int fInd = random.nextInt(functions.size());
            AffineTransform t = transforms.get(tInd);
            VariationFunction f = functions.get(fInd);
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
        return buff;
    }
}
