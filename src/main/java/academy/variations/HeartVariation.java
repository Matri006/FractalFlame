package academy.variations;

public class HeartVariation implements VariationFunction{

    @Override
    public double[] apply(double x, double y){
        double r = Math.sqrt(x*x + y*y);
        double theta = Math.atan2(y, x);
        return new double[]{
            r * Math.sin(theta * r),
            -r * Math.cos(theta * r)
        };
    }
}
