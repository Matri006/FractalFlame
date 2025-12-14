package academy.write;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class ImageWriter {
    public static void saveImage(BufferedImage buff, String path) {
        try {
            File image = new File(path);
            ImageIO.write(buff, "png", image);
        } catch (IOException e) {
            throw new RuntimeException(e); // todo
        }
    }
}
