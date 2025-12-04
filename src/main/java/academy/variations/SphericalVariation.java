package academy.variations;

public class SphericalVariation extends VariationFunction {
    public SphericalVariation(double weight) {
        super("spherical", weight);
    }

    @Override
    public double[] apply(double x, double y){
        double r = Math.pow(x, 2) + Math.pow(y, 2);
        if (r == 0) r = 1e-8;
        return new double[]{x/r, y/r};
    }
}
