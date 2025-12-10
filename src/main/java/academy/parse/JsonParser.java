package academy.parse;

import academy.config.FlameConfig;
import academy.config.AffineTransform;
import academy.variations.HeartVariation;
import academy.variations.HorseshoeVariation;
import academy.variations.LinearVariation;
import academy.variations.SphericalVariation;
import academy.variations.SwirlVariation;
import academy.variations.VariationFunction;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class JsonParser {//todo
    public static FlameConfig parse(String filename) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        JsonNode root = mapper.readTree(new File(filename));
        JsonNode size = root.get("size");
        int width = size.get("width").asInt();
        int height = size.get("height").asInt();
        double seed = root.get("seed").asDouble();
        int iterationCoun = root.get("iteration_count").asInt();
        String outputPath = root.get("output_path").asText();
        int threads = root.get("threads").asInt();
        List<VariationFunction> functions = new ArrayList<>();
        for(JsonNode node: root.get("functions")){
            String name = node.get("name").asText();
            double weight = node.get("weight").asDouble();
            VariationFunction func;
            switch (name){
                case ("swirl"):
                    func = new SwirlVariation(weight);
                    break;
                case ("horseshoe"):
                    func = new HorseshoeVariation(weight);
                    break;
                case ("heart"):
                    func = new HeartVariation(weight);
                    break;
                case ("linear"):
                    func = new LinearVariation(weight);
                    break;
                case ("spherical"):
                    func = new SphericalVariation(weight);
                    break;
                default:
                    throw new IllegalArgumentException("Неизвестная функция: " + name);
            }
            functions.add(func);
        }
        JsonNode transNode= root.get("affine_params");
        List<AffineTransform> transforms = List.of(new AffineTransform(transNode.get("a").asDouble(), transNode.get("b").asDouble(), transNode.get("c").asDouble(), transNode.get("d").asDouble(), transNode.get("e").asDouble(), transNode.get("f").asDouble()));
        boolean gammaCorrection = root.get("gamma_correction").asBoolean();
        double gamma = root.get("gamma").asDouble();
        int symmetryLevel = root.get("symmetry_level").asInt();
        return new FlameConfig(width, height, seed, iterationCoun,
            outputPath, threads, transforms, functions, gammaCorrection, gamma, symmetryLevel);
    }
}
