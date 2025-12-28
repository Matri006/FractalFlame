package academy.core;

import academy.config.AffineTransform;
import academy.variations.VariationFunction;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;

public class Worker implements Callable<Result> {
    private final int iterations;
    private final int width;
    private final int height;
    private final int symmetry;
    private final Random random;
    private final List<AffineTransform> transforms;
    private final List<VariationFunction> functions;
    private static final double SCALE = 0.5;

    public Worker(
            int iterations,
            int width,
            int height,
            int symmetry,
            long seed,
            List<AffineTransform> transforms,
            List<VariationFunction> functions) {
        this.iterations = iterations;
        this.width = width;
        this.height = height;
        this.symmetry = symmetry;
        this.transforms = transforms;
        this.functions = functions;
        random = new Random(seed);
    }

    @Override
    public Result call() {
        double[][] bright = new double[width][height];
        double[][] rSum = new double[width][height];
        double[][] gSum = new double[width][height];
        double[][] bSum = new double[width][height];
        double x = 0.0, y = 0.0;
        int warmup = 20;
        double totalWeight = calculateTotalWeight();
        for (int i = 0; i < iterations; i++) {
            double[] xy = processIteration(i, warmup, totalWeight, x, y, bright, rSum, gSum, bSum);
            x = xy[0];
            y = xy[1];
        }
        return new Result(bright, rSum, gSum, bSum);
    }

    private double calculateTotalWeight() {
        return functions.stream().mapToDouble(VariationFunction::getWeight).sum();
    }

    private double[] processIteration(
            int iteration,
            int warmup,
            double totalWeight,
            double x,
            double y,
            double[][] bright,
            double[][] rSum,
            double[][] gSum,
            double[][] bSum) {
        AffineTransform t = transforms.get(random.nextInt(transforms.size()));
        double[] xy1 = t.apply(x, y);
        double newX = 0;
        double newY = 0;
        for (VariationFunction f : functions) {
            double w = f.getWeight();
            double[] xy2 = f.apply(xy1[0], xy1[1]);
            newX += xy2[0] * w;
            newY += xy2[1] * w;
        }
        x = newX / totalWeight;
        y = newY / totalWeight;
        if (iteration > warmup) {
            processSymmetryPoints(x, y, bright, rSum, gSum, bSum);
        }
        return new double[] {x, y};
    }

    private void processSymmetryPoints(
            double x, double y, double[][] bright, double[][] rSum, double[][] gSum, double[][] bSum) {
        for (int s = 0; s < symmetry; s++) {
            double angle = 2 * Math.PI * s / symmetry;
            double rx = x * Math.cos(angle) - y * Math.sin(angle);
            double ry = x * Math.sin(angle) + y * Math.cos(angle);
            int px = (int) ((rx * SCALE + 0.5) * width);
            int py = (int) ((ry * SCALE + 0.5) * height);
            if (px >= 0 && px < width && py >= 0 && py < height) {
                updatePixel(px, py, x, y, bright, rSum, gSum, bSum);
            }
        }
    }

    private void updatePixel(
            int px, int py, double x, double y, double[][] bright, double[][] rSum, double[][] gSum, double[][] bSum) {
        bright[px][py] += 1.0;
        float hue = (float) ((Math.atan2(y, x) / (2 * Math.PI)) + 0.5);
        int rgb = java.awt.Color.HSBtoRGB(hue, 1f, 1f);
        rSum[px][py] += (rgb >> 16) & 0xFF;
        gSum[px][py] += (rgb >> 8) & 0xFF;
        bSum[px][py] += rgb & 0xFF;
    }
}
