package academy.variations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class HandkerchiefVariation extends VariationFunction {
    @JsonCreator
    public HandkerchiefVariation(@JsonProperty("weight") double weight) {
        super("handkerchief", weight);
    }

    @Override
    public double[] apply(double x, double y) {
        double r = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        double theta = Math.atan2(y, x);
        double newX = r * Math.sin(theta + r);
        double newY = r * Math.cos(theta - r);
        return new double[] {newX, newY};
    }
}
