package academy.variations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "type"
)
@JsonSubTypes({
    @JsonSubTypes.Type(value = LinearVariation.class, name = "linear"),
    @JsonSubTypes.Type(value = SwirlVariation.class, name = "swirl"),
    @JsonSubTypes.Type(value = SphericalVariation.class, name = "spherical"),
    @JsonSubTypes.Type(value = HeartVariation.class, name = "heart")
})
public abstract class VariationFunction {
    private final String name;
    private final double weight;

    @JsonCreator
    protected VariationFunction(@JsonProperty("name") String name,
                                @JsonProperty("weight") double weight){
        this.name = name;
        this.weight = weight;
    }
    public abstract double[] apply(double x, double y);
    public String grtName(){
        return this.name;
    }
    public double getWeight(){
        return this.weight;
    }
}
