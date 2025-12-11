package academy;

import academy.config.AffineTransform;
import academy.core.Result;
import academy.core.Worker;
import academy.variations.LinearVariation;
import academy.variations.VariationFunction;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class WorkerTest {
    @Test
    @DisplayName("Worker с простой конфигурацией")
    void Test1() throws Exception {
        //Arrange
        List<AffineTransform> transforms = List.of(
            new AffineTransform(0.5, 0.0, 0.0, 0.0, 0.5, 0.0)
        );
        List<VariationFunction> functions = List.of(
            new LinearVariation(1.0)
        );
        Worker worker = new Worker(1000, 100, 100, 1, 12345L, transforms, functions);

        //Act
        Result result = worker.call();

        //Assert
        assertNotNull(result);
        assertEquals(100, result.getBrightness().length);
        assertEquals(100, result.getBrightness()[0].length);
    }

    @Test
    @DisplayName("Worker с несколькими функциями")
    void Test2() throws Exception {
        //Arrange
        List<AffineTransform> transforms = List.of(
            new AffineTransform(0.5, 0.0, 0.0, 0.0, 0.5, 0.0)
        );
        List<VariationFunction> functions = List.of(
            new LinearVariation(0.5),
            new LinearVariation(0.5)
        );
        Worker worker = new Worker(500, 50, 50, 2, 12345L, transforms, functions);

        //Act
        Result result = worker.call();

        //Assert
        assertNotNull(result);
        assertEquals(50, result.getBrightness().length);
    }
}
