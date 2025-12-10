package academy.config;

import academy.variations.VariationFunction;
import java.util.List;

public record FlameConfig(
    int width,
    int height,
    double seed,
    int iterationCount,
    String outputPath,
    int threads,
    List<AffineTransform> transforms,
    List<VariationFunction> functions,
    boolean gammaCorrection,
    double gamma,
    int symmetryLevel
) { }
