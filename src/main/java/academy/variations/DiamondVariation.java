package academy.variations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class DiamondVariation extends VariationFunction {
    @JsonCreator
    public DiamondVariation(@JsonProperty("weight") double weight) {
        super("diamond", weight);
    }

    @Override
    public double[] apply(double x, double y) {
        double r = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        double theta = Math.atan2(y, x);
        double newX = Math.sin(theta) * Math.cos(r);
        double newY = Math.cos(theta) * Math.sin(r);
        return new double[] {newX, newY};
    }
}
