package academy.parse;

import academy.config.FlameConfig;
import academy.config.FlameConfigValidator;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

public class JsonParser {
    public static FlameConfig parse(String filename) throws IOException {
        ObjectMapper mapper = new ObjectMapper();
        FlameConfig res = mapper.readValue(Path.of(filename).toFile(), FlameConfig.class);
        FlameConfigValidator.validate(res);
        return res;
    }
}
