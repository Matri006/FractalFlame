package academy.parse;

import academy.config.FlameConfig;
import academy.config.AffineTransform;
import academy.config.Size;
import academy.variations.HeartVariation;
import academy.variations.HorseshoeVariation;
import academy.variations.LinearVariation;
import academy.variations.SphericalVariation;
import academy.variations.SwirlVariation;
import academy.variations.VariationFunction;
import java.io.IOException;
import java.util.List;

public class DefaultConfigLoader {
    private static final List<AffineTransform> TRANSFORMS = List.of(
        new AffineTransform(0.5, 0.2, 0.1, -0.2, 0.5, 0.0),
        new AffineTransform(0.6, -0.1, 0.25, 0.0, 0.6, 0.25),
        new AffineTransform(0.4, 0.0, 0.5, 0.1, 0.4, -0.2),
        new AffineTransform(0.5, -0.2, 0.25, 0.2, 0.5, 0.1)
    );
    private static final List<VariationFunction> FUNCTIONS = List.of(
        new LinearVariation(1.0),
        new SwirlVariation(0.7),
        new HorseshoeVariation(0.5),
        new SphericalVariation(0.6),
        new HeartVariation(0.4)
    );
    public static FlameConfig getDefaultConfig(){
        return new FlameConfig(
            new Size(1280, 720),
            987.654,
            600_000,
            "flame.png",
            3,
            TRANSFORMS,
            FUNCTIONS,
            true,
            2.2,
            5
        );
    }
}
