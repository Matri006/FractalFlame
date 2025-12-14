package academy;

import academy.config.AffineTransform;
import academy.config.FlameConfig;
import academy.config.Size;
import academy.core.FlameRenderer;
import academy.variations.LinearVariation;
import academy.variations.PolarVariation;
import academy.variations.SinusiodalVariation;
import org.junit.jupiter.api.Test;
import org.openjdk.jmh.annotations.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;


public class BenchmarkTest {
    private static final Logger LOGGER = LogManager.getLogger(BenchmarkTest.class);
    @Test
    public void Test() throws IOException {
        int[] threads = {1, 2, 4, 8};
        for(int thread: threads){
            Path outputFile = Files.createTempFile("test", ".png");
            try{
                FlameConfig config = new FlameConfig(
                    new Size(800, 600),
                    42,
                    1_000_000,
                    outputFile.toString(),
                    thread,
                    List.of(
                        new AffineTransform(0.5, 0, 0, 0.5, 0, 0),
                        new AffineTransform(0.5, 0, 0, 0.5, 1, 1)
                    ),
                    List.of(
                        new LinearVariation(1.0),
                        new SinusiodalVariation(0.5),
                        new PolarVariation(0.3)
                    ),
                    true,
                    2.2,
                    3
                );
                FlameRenderer renderer = new FlameRenderer(config);
                long start = System.currentTimeMillis();
                renderer.render();
                long end = System.currentTimeMillis();
                long delta = end - start;
                LOGGER.info(String.format(
                    "Threads: %d | Time: %d ms%n",
                    thread,
                    delta
                ));
            } finally {
                Files.deleteIfExists(outputFile);
            }
        }
    }
}
