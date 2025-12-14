package academy;

import static org.junit.jupiter.api.Assertions.*;

import academy.config.AffineTransform;
import academy.parse.CLIUtils;
import academy.variations.VariationFunction;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CLIUtilsTest {
    @Test
    @DisplayName("Парсинг строки, содержащей афинные параметры")
    void Test1() {
        // Arrange
        String params = "1,2,3,4,5,6";

        // Act
        List<AffineTransform> transforms = CLIUtils.parseAffineParams(params);

        // Assert
        assertEquals(1, transforms.size());
        AffineTransform t = transforms.get(0);
        double[] result = t.apply(1, 1);
        assertEquals(6.0, result[0], 0.001);
        assertEquals(15.0, result[1], 0.001);
    }

    @Test
    @DisplayName("Парсинг строки с одной функцией")
    void Test2() {
        // Arrange
        String functions = "linear:1.0";

        // Act
        List<VariationFunction> funcs = CLIUtils.parseFunctions(functions);

        // Assert
        assertEquals(1, funcs.size());
        assertEquals("linear", funcs.get(0).grtName());
        assertEquals(1.0, funcs.get(0).getWeight(), 0.001);
    }

    @Test
    @DisplayName("Парсинг строки с несколькими функциями")
    void Test3() {
        // Arrange
        String functions = "linear:1.0,swirl:0.5,spherical:0.3";

        // Act
        List<VariationFunction> funcs = CLIUtils.parseFunctions(functions);

        // Assert
        assertEquals(3, funcs.size());
        assertEquals("linear", funcs.get(0).grtName());
        assertEquals("swirl", funcs.get(1).grtName());
        assertEquals("spherical", funcs.get(2).grtName());
    }

    @Test
    @DisplayName("Обработка неверного формата строки")
    void Test4() {
        // Arrange
        String functions = "linear:1.0:extra";

        // Act, Assert
        assertThrows(IllegalArgumentException.class, () -> CLIUtils.parseFunctions(functions));
    }
}
