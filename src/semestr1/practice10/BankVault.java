package semestr1.practice10;

public class BankVault implements Measurable{
    private double goldKg;

    public BankVault(double goldKg) {
        this.goldKg = goldKg;
    }

    @Override
    public double getMeasure() {
        return goldKg;
    }
}

