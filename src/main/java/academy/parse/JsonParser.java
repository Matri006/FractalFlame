package academy.parse;

import academy.config.FlameConfig;
import academy.config.FlameConfigValidator;
import academy.variations.VariationFunction;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import java.io.IOException;
import java.nio.file.Path;

public class JsonParser {
    public static FlameConfig parse(String filename) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        SimpleModule variationModule = new SimpleModule();
        variationModule.addDeserializer(VariationFunction.class, new VariationFunctionDeserializer());
        mapper.registerModule(variationModule);
        FlameConfig res = mapper.readValue(Path.of(filename).toFile(), FlameConfig.class);
        FlameConfigValidator.validate(res);
        return res;
    }
}
