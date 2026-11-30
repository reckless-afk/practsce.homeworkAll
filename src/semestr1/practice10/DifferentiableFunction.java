package semestr1.practice10;

public abstract class DifferentiableFunction {
    public abstract double f(double x);

    public double derivativeAt(double x){
        double h = 0.00001;
        return (f(x + h) - f(x - h)) / (2 * h);
    }
}
