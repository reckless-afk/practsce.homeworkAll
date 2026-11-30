package semestr1.practice10;

public class VectorMathOverload {
    public static double norm(double x){
        return Math.abs(x);
    }
    public static double norm(double x, double y) {
        return Math.sqrt(x * x + y * y);
    }
    public static double norm(double[] v) {
        double sum = 0;
        for (double value : v) {
            sum = sum + value * value;
        }
        return Math.sqrt(sum);
    }
}
