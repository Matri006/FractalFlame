package academy;

import academy.config.FlameConfig;
import academy.config.FlameConfigValidator;
import academy.config.Size;
import academy.core.FlameRenderer;
import academy.parse.CLIUtils;
import academy.parse.JsonParser;
import academy.write.ImageWriter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectReader;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import java.awt.image.BufferedImage;
import java.io.IOException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import picocli.CommandLine;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;

@Command(name = "Application Example", version = "Example 1.0", mixinStandardHelpOptions = true)
public class Application implements Runnable {
    private static final Logger LOGGER = LoggerFactory.getLogger(Application.class);
    private static final ObjectReader YAML_READER =
            new ObjectMapper(new YAMLFactory()).findAndRegisterModules().reader();

    @Option(
            names = {"-w", "-width"},
            description = "ширина итогового изображения",
            defaultValue = "1920")
    private int width;

    @Option(
            names = {"-h", "--height"},
            description = "высота итогового изображения",
            defaultValue = "1080")
    private int height;

    @Option(
            names = {"--seed"},
            description = "начальное значение генератора",
            defaultValue = "5.1234")
    private double seed;

    @Option(
            names = {"-i", "--iteration-count"},
            description = "количество итераций генерации",
            defaultValue = "2500")
    private int iterationCount;

    @Option(
            names = {"-o", "--output-path"},
            description = "относительный путь до файла, в который нужно записать изображение в формате PNG",
            defaultValue = "result.png")
    private String outputPath;

    @Option(
            names = {"-t", "--threads"},
            description = "количество потоков",
            defaultValue = "1")
    private int threads;

    @Option(
            names = {"-ap", "--affine-params"},
            description = "конфигурация аффинных преобразований",
            defaultValue = "1,0,0,0,1,0")
    private String affineParams;

    @Option(
            names = {"-f", "--functions"},
            description = "строка, конфигурация применяемых методов трансформации",
            defaultValue = "linear:1.0")
    private String functions;

    @Option(
            names = {"-g", "--gamma-correction"},
            description = "",
            defaultValue = "true")
    private boolean gammaCorrection;

    @Option(
            names = {"--gamma"},
            description = "",
            defaultValue = "2.2")
    private double gamma;

    @Option(
            names = {"-s", "--symmetry-level"},
            description = "",
            defaultValue = "1")
    private int symmetryLevel;

    @Option(
            names = {"-c", "--config"},
            description = " строка, относительный путь до файла конфигурации (необязательный)")
    private String config;

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Application()).execute(args);
        System.exit(exitCode);
    }

    @Override
    public void run() {
        FlameConfig config = loadConfig();
        BufferedImage image = new FlameRenderer(config).render();
        ImageWriter.saveImage(image, config.outputPath());
    }

    private FlameConfig loadConfig() {
        if (config != null) {
            try {
                return JsonParser.parse(config);
            } catch (IOException e) {
                throw new RuntimeException("Ошибка чтения Json: " + config, e);
            }
        }
        FlameConfig res = new FlameConfig(
                new Size(this.width, this.height),
                this.seed,
                this.iterationCount,
                this.outputPath,
                this.threads,
                CLIUtils.parseAffineParams(affineParams),
                CLIUtils.parseFunctions(functions),
                gammaCorrection,
                gamma,
                symmetryLevel);
        FlameConfigValidator.validate(res);
        return res;
    }

    private boolean hasCLIParameters() {
        boolean hasParams = width != 1920
                || height != 1080
                || seed != 5.1234
                || iterationCount != 2500
                || !"result.png".equals(outputPath)
                || threads != 1
                || !"1,0,0,0,1,0".equals(affineParams)
                || !"linear:1.0".equals(functions)
                || gammaCorrection
                || gamma != 2.2
                || symmetryLevel != 1
                || config != null;
        return hasParams;
    }
}
