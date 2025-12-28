package academy;

import static org.junit.jupiter.api.Assertions.*;

import academy.config.AffineTransform;
import academy.config.FlameConfig;
import academy.config.FlameConfigValidator;
import academy.config.Size;
import academy.config.ValidationExсeption;
import academy.variations.LinearVariation;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class FlameConfigValidatorTest {
    @Test
    @DisplayName("Полностью рабочая конфигурация проходит валидацию без ошибоок")
    void Test1() {
        // Arrange
        FlameConfig config = new FlameConfig(
                new Size(800, 600),
                123.456,
                50000,
                "test.png",
                4,
                List.of(new AffineTransform(1, 0, 0, 0, 1, 0)),
                List.of(new LinearVariation(1.0)),
                true,
                2.2,
                3);

        // Act, Assert
        assertDoesNotThrow(() -> FlameConfigValidator.validate(config));
    }

    @Test
    @DisplayName("Невалидная конфигурация (ширина - отрицательное число)")
    void Test2() {
        // Arrange
        FlameConfig config = new FlameConfig(
                new Size(-100, 600),
                123.456,
                50000,
                "test.png",
                4,
                List.of(new AffineTransform(1, 0, 0, 0, 1, 0)),
                List.of(new LinearVariation(1.0)),
                true,
                2.2,
                3);

        // Act, Assert
        ValidationExсeption exception =
                assertThrows(ValidationExсeption.class, () -> FlameConfigValidator.validate(config));
        assertTrue(exception.getMessage().contains("Ширина должна быть положительным"));
    }

    @Test
    @DisplayName("Невалидная конфигурация (слишком маленькое количество итераций)")
    void Test3() {
        // Arrange
        FlameConfig config = new FlameConfig(
                new Size(800, 600),
                123.456,
                50,
                "test.png",
                4,
                List.of(new AffineTransform(1, 0, 0, 0, 1, 0)),
                List.of(new LinearVariation(1.0)),
                true,
                2.2,
                3);

        // Act, Assert
        ValidationExсeption exception =
                assertThrows(ValidationExсeption.class, () -> FlameConfigValidator.validate(config));
        assertTrue(exception.getMessage().contains("Слишком маленькое количество"));
    }

    @Test
    @DisplayName("Невалидная конфигурация (кол-во потоков превышает максимум)")
    void Test4() {
        // Arrange
        FlameConfig config = new FlameConfig(
                new Size(800, 600),
                123.456,
                50000,
                "test.png",
                10,
                List.of(new AffineTransform(1, 0, 0, 0, 1, 0)),
                List.of(new LinearVariation(1.0)),
                true,
                2.2,
                3);

        // Act, Assert
        ValidationExсeption exception =
                assertThrows(ValidationExсeption.class, () -> FlameConfigValidator.validate(config));
        assertTrue(exception.getMessage().contains("Максимально доступное"));
    }

    @Test
    @DisplayName("Невалидная конфигурация (неположительное значение веса функции)")
    void Test5() {
        // Arrange
        FlameConfig config = new FlameConfig(
                new Size(800, 600),
                123.456,
                50000,
                "test.png",
                4,
                List.of(new AffineTransform(1, 0, 0, 0, 1, 0)),
                List.of(new LinearVariation(0.0)),
                true,
                2.2,
                3);

        // Act, Assert
        ValidationExсeption exception =
                assertThrows(ValidationExсeption.class, () -> FlameConfigValidator.validate(config));
        assertTrue(exception.getMessage().contains("Вес должен быть положительным"));
    }
}
