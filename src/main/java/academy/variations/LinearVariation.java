package academy.variations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class LinearVariation extends VariationFunction {
    @JsonCreator
    public LinearVariation(@JsonProperty("weight") double weight) {
        super("linear", weight);
    }

    @Override
    public double[] apply(double x, double y) {
        return new double[] {x, y};
    }
}
