package semestr1.practice10;

public class ExponentialGrowth extends DifferentiableFunction{
    private final double a;
    private final double lambda;

    public ExponentialGrowth(double a, double lambda) {
        this.a = a;
        this.lambda = lambda;
    }

    @Override
    public double f(double x) {
        return a * Math.exp(lambda * x);
    }
}
