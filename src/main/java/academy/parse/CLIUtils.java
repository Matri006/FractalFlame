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

public class CLIUtils{
    public static List<AffineTransform> parseAffineParams(String affineParams){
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

    public static List<VariationFunction> parseFunctions(String functions){
        List<VariationFunction> functionsList = new ArrayList<>();
        String[] functionPairs = functions.split(",");
        for (String pair : functionPairs) {
            String[] parts = pair.trim().split(":");
            if (parts.length != 2) {
                throw new IllegalArgumentException("Неверный формат функции: " + pair +
                    ". Ожидается формат: name:weight");
            }
            String name = parts[0].trim();
            double weigth = Double.parseDouble(parts[1].trim());
            VariationFunction func = switch (name.toLowerCase()){
                case "linear" -> new LinearVariation(weigth);
                case "heart" -> new HeartVariation(weigth);
                case "swirl" -> new SwirlVariation(weigth);
                case "horseshoe" -> new HorseshoeVariation(weigth);
                case "spherical" -> new SphericalVariation(weigth);
                default -> throw new IllegalArgumentException("Неизвестное название функции: " + name);
            };
            functionsList.add(func);
        }
        return functionsList;
    }
}
