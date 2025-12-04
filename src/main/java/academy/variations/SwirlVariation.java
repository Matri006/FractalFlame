package academy.variations;

public class SwirlVariation extends VariationFunction {
    public SwirlVariation(double weight) {
        super("swirl", weight);
    }

    @Override
    public double[] apply(double x, double y){
        double r = Math.pow(x, 2) + Math.pow(y, 2);
        double newX = x * Math.sin(r) - y*Math.cos(r);
        double newY = x * Math.cos(r) + y*Math.sin(r);
        return new double[]{newX, newY};
    }

}
