package semestr1.practice10;

public class CpuCore implements Measurable {
    private double ggc;

    public CpuCore(double ggc){
        this.ggc = ggc;
    }
    @Override
    public double getMeasure() {
        return ggc;
    }
}

