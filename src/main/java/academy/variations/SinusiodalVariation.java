package academy.variations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SinusiodalVariation extends VariationFunction {
    @JsonCreator
    public SinusiodalVariation(@JsonProperty("weight") double weight) {
        super("sinusoidal", weight);
    }

    @Override
    public double[] apply(double x, double y) {
        double newX = Math.sin(x);
        double newY = Math.sin(y);
        return new double[] {newX, newY};
    }
}
