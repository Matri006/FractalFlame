package academy.variations;

public class SphericalVariation implements VariationFunction{

    @Override
    public double[] apply(double x, double y){
        double r = Math.pow(x, 2) + Math.pow(y, 2);
        if (r == 0) r = 1e-8;
        return new double[]{x/r, y/r};
    }
}
