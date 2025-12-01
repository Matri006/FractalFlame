package academy.variations;

public class LinearVariation implements VariationFunction{

    @Override
    public double[] apply(double x, double y){
        return new double[]{x, y};
    }
}
