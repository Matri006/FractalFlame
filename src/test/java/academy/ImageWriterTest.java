package academy;

import static org.junit.jupiter.api.Assertions.*;

import academy.write.ImageWriter;
import java.awt.image.BufferedImage;
import java.io.File;
import java.nio.file.Path;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class ImageWriterTest {

    @TempDir
    Path tempDir;

    @Test
    @DisplayName("Сохранение изображения в файл")
    void Test1() {
        // Arrange
        BufferedImage image = new BufferedImage(100, 100, BufferedImage.TYPE_INT_RGB);
        String filePath = tempDir.resolve("test_output.png").toString();

        // Act
        assertDoesNotThrow(() -> ImageWriter.saveImage(image, filePath));

        // Assert
        File outputFile = Path.of(filePath).toFile();
        assertTrue(outputFile.exists());
        assertTrue(outputFile.length() > 0);
    }

    @Test
    @DisplayName("Проверка невалидного пути")
    void Test2() {
        // Arrange
        BufferedImage image = new BufferedImage(10, 10, BufferedImage.TYPE_INT_RGB);
        String invalidPath = "/invalid/path/test.png";

        // Act, Assert
        assertThrows(RuntimeException.class, () -> ImageWriter.saveImage(image, invalidPath));
    }
}
