package academy;

import static org.junit.jupiter.api.Assertions.*;

import academy.config.AffineTransform;
import academy.config.FlameConfig;
import academy.config.FlameConfigValidator;
import academy.config.Size;
import academy.config.ValidationExсeption;
import academy.variations.LinearVariation;
import academy.variations.SphericalVariation;
import java.util.List;
import org.junit.jupiter.api.Test;

public class EdgeCaseTest {
    @Test
    void Test1() {
        // Arrange
        FlameConfig config = new FlameConfig(
                new Size(800, 600),
                123.456,
                50000,
                "test.png",
                8,
                List.of(new AffineTransform(1, 0, 0, 0, 1, 0)),
                List.of(new LinearVariation(1.0)),
                true,
                2.2,
                3);

        // Act, Assert
        assertDoesNotThrow(() -> FlameConfigValidator.validate(config));
    }

    @Test
    void Test2() {
        // Arrange
        FlameConfig config = new FlameConfig(
                new Size(800, 600),
                123.456,
                50000,
                "test.png",
                8,
                List.of(new AffineTransform(1, 0, 0, 0, 1, 0)),
                List.of(new LinearVariation(1.0)),
                true,
                2.2,
                3);

        // Act, Assert
        assertDoesNotThrow(() -> FlameConfigValidator.validate(config));
    }

    @Test
    void Test3() {
        // Arrange
        FlameConfig config = new FlameConfig(
                new Size(800, 600),
                123.456,
                50000,
                "test.png",
                4,
                List.of(new AffineTransform(1, 0, 0, 0, 1, 0)),
                List.of(new LinearVariation(0.0001)),
                true,
                2.2,
                3);

        // Act, Assert
        assertThrows(ValidationExсeption.class, () -> FlameConfigValidator.validate(config));
    }

    @Test
    void Test4() {
        // Arrange
        SphericalVariation spherical = new SphericalVariation(1.0);

        // Act
        double[] result = spherical.apply(0.0, 0.0);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.length);
        assertFalse(Double.isNaN(result[0]));
        assertFalse(Double.isNaN(result[1]));
    }
}
