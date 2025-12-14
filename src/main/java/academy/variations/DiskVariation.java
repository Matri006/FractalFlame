package academy.variations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class DiskVariation extends VariationFunction {
    @JsonCreator
    public DiskVariation(@JsonProperty("weight") double weight) {
        super("disk", weight);
    }

    @Override
    public double[] apply(double x, double y) {
        double r = Math.sqrt(x * x + y * y);
        double theta = Math.atan2(y, x);
        double newX = theta / Math.PI * Math.sin(Math.PI * r);
        double newY = theta / Math.PI * Math.cos(Math.PI * r);
        return new double[] {newX, newY};
    }
}
