package academy.parse;

import academy.variations.DiamondVariation;
import academy.variations.DiskVariation;
import academy.variations.HandkerchiefVariation;
import academy.variations.HeartVariation;
import academy.variations.HorseshoeVariation;
import academy.variations.HyperbolicVariation;
import academy.variations.LinearVariation;
import academy.variations.PolarVariation;
import academy.variations.SinusiodalVariation;
import academy.variations.SphericalVariation;
import academy.variations.SpiralVariation;
import academy.variations.SwirlVariation;
import academy.variations.VariationFunction;
import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.IOException;
import java.util.Map;

public final class VariationFunctionDeserializer extends JsonDeserializer<VariationFunction> {

    private static final Map<String, Class<? extends VariationFunction>> REGISTRY = Map.ofEntries(
            Map.entry("linear", LinearVariation.class),
            Map.entry("swirl", SwirlVariation.class),
            Map.entry("spherical", SphericalVariation.class),
            Map.entry("heart", HeartVariation.class),
            Map.entry("diamond", DiamondVariation.class),
            Map.entry("disk", DiskVariation.class),
            Map.entry("horseshoe", HorseshoeVariation.class),
            Map.entry("handkerchief", HandkerchiefVariation.class),
            Map.entry("hyperbolic", HyperbolicVariation.class),
            Map.entry("polar", PolarVariation.class),
            Map.entry("sinusoidal", SinusiodalVariation.class),
            Map.entry("spiral", SpiralVariation.class));

    @Override
    public VariationFunction deserialize(JsonParser p, DeserializationContext ctx) throws IOException {
        ObjectMapper mapper = (ObjectMapper) p.getCodec();
        JsonNode node = mapper.readTree(p);
        String name = node.get("name").asText();
        Class<? extends VariationFunction> impl = REGISTRY.get(name);
        if (impl == null) {
            throw new JsonMappingException(p, "Неизвестная функция: " + name);
        }
        return mapper.treeToValue(node, impl);
    }
}
