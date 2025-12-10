package academy.parse;


import academy.config.FlameConfig;
import academy.config.AffineTransform;
import academy.config.Size;
import academy.variations.HeartVariation;
import academy.variations.HorseshoeVariation;
import academy.variations.LinearVariation;
import academy.variations.SphericalVariation;
import academy.variations.SwirlVariation;
import academy.variations.VariationFunction;
import picocli.CommandLine.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CLIParser implements Runnable{
    @Option(names = {"w", "width"}, required = true, description = "ширина итогового изображения")
    private int width;
    @Option(names = {"h", "height"}, required = true, description = "высота итогового изображения")
    private int height;
    @Option(names = {"seed"}, required = true, description = "начальное значение генератора")
    private double seed;
    @Option(names = {"i", "iteration-count"}, required = true, description = "количество итераций генерации")
    private int iterationCount;
    @Option(names = {"o", "output-path"}, required = true, description = "относительный путь до файла, в который нужно записать изображение в формате PNG")
    private String outputPath;
    @Option(names = {"t", "threads"}, required = true, description = "количество потоков")
    private int threads;
    @Option(names = {"ap", "affine-params"}, required = true, description = "конфигурация аффинных преобразований")
    private String affineParams;
    @Option(names = {"f", "functions"}, required = true, description = "трока, конфигурация применяемых методов трансформации")
    private String functions;
    @Option(names = {"c", "config"}, description = " строка, относительный путь до файла конфигурации (необязательный)")
    private String config;

    private FlameConfig flameConfig;

    @Override
    public void run(){
        CLIParser parser = new CLIParser();
        flameConfig = parser.parse();
    }

    public FlameConfig parse(){
        return new FlameConfig(new Size(this.width, this.height), this.seed, this.iterationCount, this.outputPath, this.threads, parseAffineParams(), parseFunctions(), true, 1, 1);
    }

    private List<AffineTransform> parseAffineParams(){
        Pattern pattern = Pattern.compile("\\d+");
        Matcher matcher = pattern.matcher(affineParams);
        ArrayList<Integer> numbers = new ArrayList<>();
        while (matcher.find()) {
            numbers.add(Integer.parseInt(matcher.group()));
        }
        int a = numbers.get(0);
        int b = numbers.get(1);
        int c = numbers.get(2);
        int d = numbers.get(3);
        int e = numbers.get(4);
        int f = numbers.get(5);
        return List.of(new AffineTransform(a, b, c, d, e, f));
    }

    private List<VariationFunction> parseFunctions(){
        List<VariationFunction> functionsList = new ArrayList<>();
        Pattern pattern = Pattern.compile("<([^>]+)>:<([^>]+)>");
        Matcher matcher = pattern.matcher(functions);
        while (matcher.find()) {
            String name = matcher.group(1);
            double weigth = Double.parseDouble(matcher.group(2));
            VariationFunction func = null;
            switch (name){
                case("linear"):
                    func = new LinearVariation(weigth);
                    break;
                case("heart"):
                    func = new HeartVariation(weigth);
                    break;
                case("swirl"):
                    func = new SwirlVariation(weigth);
                    break;
                case("horseshoe"):
                    func = new HorseshoeVariation(weigth);
                    break;
                case("spherical"):
                    func = new SphericalVariation(weigth);
                    break;
                default:
                    throw new IllegalArgumentException("Неизвестное название функции: " + name);

            }
            functionsList.add(func);
        }
        return functionsList;
    }
    public FlameConfig getFlameConfig(){
        return this.flameConfig;
    }
}
