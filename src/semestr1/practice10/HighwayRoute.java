package semestr1.practice10;

public class HighwayRoute implements Measurable{
    private double km;

    public HighwayRoute(double km){
        this.km = km;
    }
    @Override
    public double getMeasure() {
        return km;
    }

}
