package semestr1.practice10;

public class NaturalLogFunction extends DifferentiableFunction {
    private final double k;

    public NaturalLogFunction(double k) {
        this.k = k;
    }

    @Override
    public double f(double x) {
        if (x <= 0) {
            throw new IllegalArgumentException("x має бути більше 0");
        }
        return k * Math.log(x);
    }
}