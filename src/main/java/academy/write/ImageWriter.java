package academy.write;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import javax.imageio.ImageIO;

public class ImageWriter {
    public static void saveImage(BufferedImage buff, String path) {
        try {
            File image = Path.of(path).toFile();
            ImageIO.write(buff, "png", image);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка записи в файл", e);
        }
    }
}
