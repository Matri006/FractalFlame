package academy.parse;

import academy.config.FlameConfig;
import academy.config.AffineTransform;
import academy.config.Size;
import academy.variations.HorseshoeVariation;
import academy.variations.LinearVariation;
import academy.variations.SwirlVariation;
import academy.variations.VariationFunction;
import java.io.IOException;
import java.util.List;

public class ConfigLoader {
    private static final List<AffineTransform> TRANSFORMS = List.of(
        new AffineTransform(0.5, 0.0, 0.0, 0.5, -0.5, -0.5),
        new AffineTransform(0.5, 0.0, 0.0, 0.5,  0.5, -0.5),
        new AffineTransform(0.5, 0.0, 0.0, 0.5,  0.0,  0.5)
    );
    private static final List<VariationFunction> FUNCTIONS = List.of(
        new LinearVariation(1.0),
        new SwirlVariation(0.8),
        new HorseshoeVariation(0.6)
    );
    public static FlameConfig getDefaultConfig(){
        return new FlameConfig(
            new Size(1024, 1024),
            2.12345,
            500_000,
            "output.png",
            4,
            TRANSFORMS,
            FUNCTIONS,
            true,
            2.2,
            1
        );
    }
    public static FlameConfig getCLIConfig(){
        CLIParser cliParser = new CLIParser();
        return cliParser.getFlameConfig();
    }

    public static FlameConfig getJsonConfig(String filename) throws IOException {
        return JsonParser.parse(filename);

    }
}
