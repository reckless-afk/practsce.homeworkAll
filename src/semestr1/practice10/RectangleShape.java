package semestr1.practice10;

public class RectangleShape extends Shape2D {
    private final double a;
    private final double b;

    public RectangleShape(double a, double b) {
        this.a = a;
        this.b = b;
    }

    @Override
    public double getArea() {
        return a * b;
    }

    @Override
    public double getPerimeter() {
        return 2 * (a + b);
    }
}