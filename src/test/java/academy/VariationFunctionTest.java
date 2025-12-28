package academy;

import static org.junit.jupiter.api.Assertions.*;

import academy.variations.HorseshoeVariation;
import academy.variations.LinearVariation;
import academy.variations.SphericalVariation;
import academy.variations.SwirlVariation;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class VariationFunctionTest {
    @Test
    @DisplayName("Тест линейной вариации")
    void Test1() {
        // Arrange
        LinearVariation linear = new LinearVariation(1.0);

        // Act
        double[] res = linear.apply(2.0, 3.0);

        // Assert
        assertArrayEquals(new double[] {2.0, 3.0}, res, 0.001);
        assertEquals("linear", linear.getName());
        assertEquals(1.0, linear.getWeight(), 0.001);
    }

    @Test
    @DisplayName("Тест спиральной вариации")
    void Test2() {
        // Arrange
        SwirlVariation swirl = new SwirlVariation(0.7);

        // Act
        double[] res = swirl.apply(0.0, 0.0);

        // Assert
        assertArrayEquals(new double[] {0.0, 0.0}, res, 0.001);
        assertEquals("swirl", swirl.getName());
        assertEquals(0.7, swirl.getWeight(), 0.001);
    }

    @Test
    @DisplayName("Тест сферической вариации")
    void Test3() {
        // Arrange
        SphericalVariation spherical = new SphericalVariation(0.6);

        // Act
        double[] res = spherical.apply(2.0, 0.0);

        // Assert
        assertEquals(0.5, res[0], 0.001);
        assertEquals(0.0, res[1], 0.001);
    }

    @Test
    @DisplayName("Тест вариации в виде подковы")
    void Test4() {
        // Arrange
        HorseshoeVariation horseshoe = new HorseshoeVariation(0.5);

        // Act
        double[] res = horseshoe.apply(1.0, 0.0);

        // Assert
        assertArrayEquals(new double[] {1.0, 0.0}, res, 0.001);
        assertEquals(0.5, horseshoe.getWeight(), 0.001);
    }
}
