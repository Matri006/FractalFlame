package academy.core;

public class Result {
    private final double[][] brightness;
    private final double[][] rSum;
    private final double[][] gSum;
    private final double[][] bSum;

    public Result(double[][] brightness, double[][] rSum, double[][] gSum, double[][] bSum){
        this.brightness = brightness;
        this.rSum = rSum;
        this.gSum = gSum;
        this.bSum = bSum;
    }
    public double[][] getBrightness() {
        return brightness;
    }

    public double[][] getRsum() {
        return rSum;
    }

    public double[][] getGsum() {
        return gSum;
    }

    public double[][] getBsum() {
        return bSum;
    }


}
