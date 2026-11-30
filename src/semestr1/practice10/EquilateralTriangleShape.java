package semestr1.practice10;

public class EquilateralTriangleShape extends Shape2D{
    private final double a;
    public EquilateralTriangleShape(double a) {
        this.a = a;
    }
    @Override
    public double getArea() {
        return Math.sqrt(3) / 4 * a * a;
    }

    @Override
    public double getPerimeter() {
        return 3 * a;
    }
}