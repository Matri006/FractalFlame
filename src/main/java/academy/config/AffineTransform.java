package academy.config;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

public class AffineTransform {
    private final double a;
    private final double b;
    private final double c;
    private final double d;
    private final double e;
    private final double f;

    @JsonCreator
    public AffineTransform(@JsonProperty("a") double a,
                           @JsonProperty("b") double b,
                           @JsonProperty("c") double c,
                           @JsonProperty("d") double d,
                           @JsonProperty("e") double e,
                           @JsonProperty("f") double f) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
        this.e = e;
        this.f = f;
    }
    public double[] apply(double x, double y){
        double newX = a * x + b * y + c;
        double newY = d * x + e * y + f;
        return new double[]{newX, newY};
    }
}
