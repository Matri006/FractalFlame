package academy.variations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class HorseshoeVariation extends VariationFunction {
    @JsonCreator
    public HorseshoeVariation(@JsonProperty("weight") double weight) {
        super("horseshoe", weight);
    }

    @Override
    public double[] apply(double x, double y) {
        double r = Math.sqrt(Math.pow(x, 2) + Math.pow(y, 2));
        double newX = (x - y) * (y + x) / (r == 0 ? 1e-8 : r);
        ;
        double newY = (2 * x * y) / (r == 0 ? 1e-8 : r);
        ;
        return new double[] {newX, newY};
    }
}
