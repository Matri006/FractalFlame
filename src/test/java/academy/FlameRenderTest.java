package academy;

import static org.junit.jupiter.api.Assertions.*;

import academy.config.AffineTransform;
import academy.config.FlameConfig;
import academy.config.Size;
import academy.core.FlameRenderer;
import academy.variations.LinearVariation;
import java.awt.image.BufferedImage;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class FlameRenderTest {
    @Test
    @DisplayName("Рендеринг в однопоточном режиме")
    void Test1() {
        // Arrange
        FlameConfig config = new FlameConfig(
                new Size(100, 100),
                123.456,
                1000,
                "test.png",
                1,
                List.of(new AffineTransform(0.5, 0.0, 0.0, 0.0, 0.5, 0.0)),
                List.of(new LinearVariation(1.0)),
                false,
                2.2,
                1);
        FlameRenderer renderer = new FlameRenderer(config);

        // Act
        BufferedImage image = renderer.render();

        // Assert
        assertNotNull(image);
        assertEquals(100, image.getWidth());
        assertEquals(100, image.getHeight());
        assertEquals(BufferedImage.TYPE_INT_RGB, image.getType());
    }

    @Test
    @DisplayName("Рендеринг в многопоточном режиме")
    void Test2() {
        // Arrange
        FlameConfig config = new FlameConfig(
                new Size(100, 100),
                123.456,
                1000,
                "test.png",
                2,
                List.of(new AffineTransform(0.5, 0.0, 0.0, 0.0, 0.5, 0.0)),
                List.of(new LinearVariation(1.0)),
                false,
                2.2,
                1);
        FlameRenderer renderer = new FlameRenderer(config);

        // Act
        BufferedImage image = renderer.render();

        // Assert
        assertNotNull(image);
        assertEquals(100, image.getWidth());
        assertEquals(100, image.getHeight());
    }
}
