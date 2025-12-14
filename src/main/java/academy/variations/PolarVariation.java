package academy.variations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class PolarVariation extends VariationFunction {
    @JsonCreator
    public PolarVariation(@JsonProperty("weight") double weight) {
        super("polar", weight);
    }

    @Override
    public double[] apply(double x, double y) {
        double r = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        double theta = Math.atan2(y, x);
        double newX = theta / Math.PI;
        double newY = r - 1;
        return new double[] {newX, newY};
    }
}
