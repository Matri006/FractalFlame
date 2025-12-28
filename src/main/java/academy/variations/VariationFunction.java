package academy.variations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public abstract class VariationFunction {
    private final String name;
    private final double weight;

    @JsonCreator
    protected VariationFunction(@JsonProperty("name") String name, @JsonProperty("weight") double weight) {
        this.name = name;
        this.weight = weight;
    }

    public abstract double[] apply(double x, double y);

    public String getName() {
        return this.name;
    }

    public double getWeight() {
        return this.weight;
    }
}
