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
    private static final int MIN_SIZE = 0;
    private static final int MAX_SIZE = 10000;
    private static final int MIN_ITERATION_COUNT = 100;
    private static final int MAX_ITERATION_COUNT = 10_000_000;
    private static final int MIN_THREADS = 0;
    private static final int MAX_THREADS = 8;
    private static final int MIN_WEIGHT = 0;
    private static final int MAX_WEIGHT = 1000;
    private static final double MIN_TOTAL_WEIGHT = 0.001;
    private static final int MAX_FILENAME_LENGTH = 255;
    private static final double MAX_SEED = 1e100;
    private static final int MAX_GAMMA = 10;
    private static final double MIN_GAMMA = 0.1;
    private static final int MIN_SYMMETRY_LEVEL = 1;
    private static final int MAX_SYMMETRY_LEVEL = 24;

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
            throw new ValidationExсeption("Неправильная конфигурация параметров: ", errors);
        }
        LOGGER.info("Проверка FlameConfig завершилась удачно");
    }

    public static void validateSize(FlameConfig config, List<String> errors) {
        if (config.size().width() <= MIN_SIZE) {
            errors.add(
                    "Ширина должна быть положительным числом: " + config.size().width());
        }
        if (config.size().height() <= MIN_SIZE) {
            errors.add(
                    "Высота должна быть положительным числом: " + config.size().height());
        }
        if (config.size().width() > MAX_SIZE) {
            errors.add("Слишком большая ширина: " + config.size().width());
        }
        if (config.size().height() > MAX_SIZE) {
            errors.add("Слишком большая высота: " + config.size().height());
        }
    }

    public static void validateIterations(FlameConfig config, List<String> errors) {
        if (config.iterationCount() < MIN_ITERATION_COUNT) {
            errors.add("Слишком маленькое количество итераций: " + config.iterationCount());
        }
        if (config.iterationCount() > MAX_ITERATION_COUNT) {
            errors.add("Слишком большое количество итераций: " + config.iterationCount());
        }
    }

    public static void validateThreads(FlameConfig config, List<String> errors) {
        if (config.threads() <= MIN_THREADS) {
            errors.add("Число потоков должно быть положительное: " + config.threads());
        }
        if (config.threads() > MAX_THREADS) {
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
            if (weight <= MIN_WEIGHT) {
                errors.add("Вес должен быть положительным для функции: " + func.getName());
            }
            if (weight > MAX_WEIGHT) {
                errors.add("Слишком большой вес функции: " + func.getName());
            }
            totalWeight += weight;
        }
        if (totalWeight <= 0) {
            errors.add("Общий вес всех функций должен быть положительным");
        }
        if (totalWeight < MIN_TOTAL_WEIGHT) {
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
            if (outputPath == null || outputPath.isBlank()) {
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
            if (fileName.length() > MAX_FILENAME_LENGTH) {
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
        if (Math.abs(config.seed()) > MAX_SEED) {
            errors.add("Seed слишком большое число");
        }
    }

    public static void validateGamma(FlameConfig config, List<String> errors) {
        if (config.gammaCorrection()) {
            if (config.gamma() <= 0) {
                errors.add("Gamma значение должно быть положительным числом: " + config.gamma());
            }
            if (config.gamma() > MAX_GAMMA) {
                errors.add("Gamma значение слишком большое, максимальное значение - 10: " + config.gamma());
            }
            if (config.gamma() < MIN_GAMMA) {
                errors.add("Gamma значение слишком маленькое, минимальное значение - 0.1: " + config.gamma());
            }
        }
    }

    public static void validateSymmetry(FlameConfig config, List<String> errors) {
        if (config.symmetryLevel() < MIN_SYMMETRY_LEVEL) {
            errors.add("Symmetry level не может быть меньше 1: " + config.symmetryLevel());
        }
        if (config.symmetryLevel() > MAX_SYMMETRY_LEVEL) {
            errors.add("Symmetry level не может быть больше 24: " + config.symmetryLevel());
        }
    }
}
