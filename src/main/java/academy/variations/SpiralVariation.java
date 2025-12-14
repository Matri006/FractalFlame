package academy.variations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SpiralVariation extends VariationFunction {
    @JsonCreator
    public SpiralVariation(@JsonProperty("weight") double weight) {
        super("spiral", weight);
    }

    @Override
    public double[] apply(double x, double y) {
        double r = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        if (r == 0) return new double[] {0, 0};
        double theta = Math.atan2(y, x);
        double newX = (Math.cos(theta) + Math.sin(r)) / r;
        double newY = (Math.sin(theta) - Math.cos(r)) / r;
        return new double[] {newX, newY};
    }
}
