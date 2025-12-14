package academy.variations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class HyperbolicVariation extends VariationFunction {
    @JsonCreator
    public HyperbolicVariation(@JsonProperty("weight") double weight) {
        super("hyperbolic", weight);
    }

    @Override
    public double[] apply(double x, double y) {
        double r = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        if (r == 0) return new double[] {0, 0};
        double theta = Math.atan2(y, x);
        double newX = Math.sin(theta) / r;
        double newY = r * Math.cos(theta);
        return new double[] {newX, newY};
    }
}
