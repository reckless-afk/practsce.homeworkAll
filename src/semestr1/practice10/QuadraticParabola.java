package semestr1.practice10;

public class QuadraticParabola extends DifferentiableFunction{
    private final  double a;
    private final  double b;
    private final  double c;

    public QuadraticParabola(double a,double b,double c){
        this.a = a;
        this.b = b;
        this.c = c;
    }
    @Override
    public double f(double x) {
        return a * x * x + b * x + c;
    }
}
