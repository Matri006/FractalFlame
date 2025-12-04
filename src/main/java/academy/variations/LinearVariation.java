package academy.variations;

public class LinearVariation extends VariationFunction {
    public LinearVariation(double weight) {
        super("linear", weight);
    }

    @Override
    public double[] apply(double x, double y){
        return new double[]{x, y};
    }
}
