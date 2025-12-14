package academy;

import static org.junit.jupiter.api.Assertions.*;

import academy.config.FlameConfig;
import academy.parse.JsonParser;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class JsonParserTest {
    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Парсинг валидного Json файла в объект конфигурации")
    void Test() throws IOException {
        // Arrange
        String jsonContent =
                """
            {
                "size": {"width": 800, "height": 600},
                "seed": 123.456,
                "iteration_count": 50000,
                "output_path": "output.png",
                "threads": 4,
                "affine_params": [
                    {"a": 1, "b": 0, "c": 0, "d": 0, "e": 1, "f": 0}
                ],
                "functions": [
                    {"type": "linear", "weight": 1.0}
                ],
                "gamma_correction": true,
                "gamma": 2.2,
                "symmetry_level": 3
            }
            """;
        File jsonFile = tempDir.resolve("config.json").toFile();
        try (BufferedWriter writer = Files.newBufferedWriter(jsonFile.toPath())) {
            writer.write(jsonContent);
        }

        // Act
        FlameConfig config = JsonParser.parse(jsonFile.getPath());

        // Assert
        assertNotNull(config);
        assertEquals(800, config.size().width());
        assertEquals(600, config.size().height());
        assertEquals(123.456, config.seed(), 0.001);
        assertEquals(50000, config.iterationCount());
        assertEquals("output.png", config.outputPath());
    }
}
