package academy.config;

import academy.variations.VariationFunction;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class FlameConfigValidator {
    private static final Logger LOGGER = LoggerFactory.getLogger(FlameConfigValidator.class);

    public static void validate(FlameConfig config) {
        List<String> errors = new ArrayList<>();
        validateSize(config, errors);
        validateIterations(config, errors);
        validateThreads(config, errors);
        validateFunctions(config, errors);
        validateTransforms(config, errors);
        validateOutputPath(config, errors);
        validateSeed(config, errors);
        validateGamma(config, errors);
        validateSymmetry(config, errors);
        if (!errors.isEmpty()) {
            LOGGER.error("Проверка FlameConfig завершилась неудачно. Количество ошибок={}", errors.size());
            errors.forEach(err -> LOGGER.error("Ошибка:  {}", err));
            throw new ValidationExeption("Неправильная конфигурация параметров: ", errors);
        }
        LOGGER.info("Проверка FlameConfig завершилась удачно");
    }

    public static void validateSize(FlameConfig config, List<String> errors) {
        if (config.size().width() <= 0) {
            errors.add(
                    "Ширина должна быть положительным числом: " + config.size().width());
        }
        if (config.size().height() <= 0) {
            errors.add(
                    "Высота должна быть положительным числом: " + config.size().height());
        }
        if (config.size().width() > 10000) {
            errors.add("Слишком большая ширина: " + config.size().width());
        }
        if (config.size().height() > 10000) {
            errors.add("Слишком большая высота: " + config.size().height());
        }
    }

    public static void validateIterations(FlameConfig config, List<String> errors) {
        if (config.iterationCount() < 100) {
            errors.add("Слишком маленькое количество итераций: " + config.iterationCount());
        }
        if (config.iterationCount() > 10_000_000) {
            errors.add("Слишком большое количество итераций: " + config.iterationCount());
        }
    }

    public static void validateThreads(FlameConfig config, List<String> errors) {
        if (config.threads() <= 0) {
            errors.add("Число потоков должно быть положительное: " + config.threads());
        }
        if (config.threads() > 8) {
            errors.add("Максимально доступное количество потоков - 8: " + config.threads());
        }
    }

    public static void validateFunctions(FlameConfig config, List<String> errors) {
        if (config.functions() == null || config.functions().isEmpty()) {
            errors.add("Вариации функций не заданы");
            return;
        }
        double totalWeight = 0;
        for (VariationFunction func : config.functions()) {
            double weight = func.getWeight();
            if (weight <= 0) {
                errors.add("Вес должен быть положительным для функции: " + func.grtName());
            }
            if (weight > 1000) {
                errors.add("Слишком большой вес функции: " + func.grtName());
            }
            totalWeight += weight;
        }
        if (totalWeight <= 0) {
            errors.add("Общий вес всех функций должен быть положительным");
        }
        if (totalWeight < 0.001) {
            errors.add("Общий вес всех функций слишком маленький");
        }
    }

    public static void validateTransforms(FlameConfig config, List<String> errors) {
        if (config.transforms() == null || config.transforms().isEmpty()) {
            errors.add("Афинные параметры должны быть заданы");
        }
    }

    public static void validateOutputPath(FlameConfig config, List<String> errors) {
        try {
            String outputPath = config.outputPath();
            if (outputPath == null || outputPath.trim().isEmpty()) {
                errors.add("Путь для выходного файла не может быть пустым");
                return;
            }
            Path path = Path.of(outputPath);
            Path parent = path.getParent();
            if (parent != null && !Files.exists(parent)) {
                try {
                    Files.createDirectories(parent);
                } catch (Exception e) {
                    errors.add("Невозможно создать директорию: " + parent);
                }
            }
            Path fileNamePath = path.getFileName();
            if (fileNamePath == null) {
                errors.add("Некорректное имя выходного файла: " + outputPath);
                return;
            }
            String fileName = fileNamePath.toString();
            if (!fileName.toLowerCase().endsWith(".png")) {
                errors.add("Расширение должно быть .png: " + fileName);
            }
            if (fileName.length() > 255) {
                errors.add("Имя выходного файла слишком большое");
            }
        } catch (Exception e) {
            errors.add("Неправильный параметр outputPath '" + config.outputPath() + "': " + e.getMessage());
        }
    }

    public static void validateSeed(FlameConfig config, List<String> errors) {
        if (Double.isNaN(config.seed())) {
            errors.add("seed не может быть NaN");
        }
        if (Double.isInfinite(config.seed())) {
            errors.add("Seed должен быть конечным числом");
        }
        if (Math.abs(config.seed()) > 1e100) {
            errors.add("Seed слишком большое число");
        }
    }

    public static void validateGamma(FlameConfig config, List<String> errors) {
        if (config.gammaCorrection()) {
            if (config.gamma() <= 0) {
                errors.add("Gamma значение должно быть положительным числом: " + config.gamma());
            }
            if (config.gamma() > 10) {
                errors.add("Gamma значение слишком большое, максимальное значение - 10: " + config.gamma());
            }
            if (config.gamma() < 0.1) {
                errors.add("Gamma значение слишком маленькое, минимальное значение - 0.1: " + config.gamma());
            }
        }
    }

    public static void validateSymmetry(FlameConfig config, List<String> errors) {
        if (config.symmetryLevel() < 1) {
            errors.add("Symmetry level не может быть меньше 1: " + config.symmetryLevel());
        }
        if (config.symmetryLevel() > 24) {
            errors.add("Symmetry level не может быть больше 24: " + config.symmetryLevel());
        }
    }
}
