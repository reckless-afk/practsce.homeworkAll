package semestr1.practice10;

public class DecliningBalanceAsset extends IndustrialAsset {
    private final double rate;

    public DecliningBalanceAsset(String name, double initialCost, int usefulLifeYears, double rate) {
        super(name, initialCost, usefulLifeYears);
        this.rate = rate;
    }

    @Override
    public double getBookValueAfterYears(int years) {
        return initialCost * Math.pow(1 - rate, years);
    }
}