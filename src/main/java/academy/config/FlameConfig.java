package academy.config;

import academy.variations.VariationFunction;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public record FlameConfig(
        @JsonProperty("size") Size size,
        @JsonProperty("seed") double seed,
        @JsonProperty("iteration_count") int iterationCount,
        @JsonProperty("output_path") String outputPath,
        @JsonProperty("threads") int threads,
        @JsonProperty("affine_params") List<AffineTransform> transforms,
        @JsonProperty("functions") List<VariationFunction> functions,
        @JsonProperty("gamma_correction") boolean gammaCorrection,
        @JsonProperty("gamma") double gamma,
        @JsonProperty("symmetry_level") int symmetryLevel) {}
