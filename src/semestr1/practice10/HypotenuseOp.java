package semestr1.practice10;

public class HypotenuseOp extends BinaryOperation{
    @Override
    public double apply(double a, double b) {
        return Math.sqrt(a * a + b * b);
    }
}
