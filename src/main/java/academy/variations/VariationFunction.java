package academy.variations;

public abstract class VariationFunction {
    private final String name;
    private final double weight;
    protected VariationFunction(String name, double weight){
        this.name = name;
        this.weight = weight;
    }
    public abstract double[] apply(double x, double y);
    public String grtName(){
        return this.name;
    }
    public double getWeight(){
        return this.weight;
    }
}
