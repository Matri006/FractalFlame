package academy.variations;

public class HorseshoeVariation extends VariationFunction {
    public HorseshoeVariation(double weight) {
        super("horseshoe", weight);
    }

    @Override
    public double[] apply(double x, double y){
        double r = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        double newX = (x-y)*(y+x)/(r == 0 ? 1e-8 : r);;
        double newY = (2*x*y) /(r == 0 ? 1e-8 : r);;
        return new double[]{newX, newY};
    }
}
