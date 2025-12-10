package academy.variations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class HeartVariation extends VariationFunction {
    @JsonCreator
    public HeartVariation(@JsonProperty("weiight") double weight) {
        super("heart", weight);
    }

    @Override
    public double[] apply(double x, double y){
        double r = Math.sqrt(x*x + y*y);
        double theta = Math.atan2(y, x);
        return new double[]{
            r * Math.sin(theta * r),
            -r * Math.cos(theta * r)
        };
    }
}
