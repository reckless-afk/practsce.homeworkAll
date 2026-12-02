package semestr1.practice10;

public class LinearDepreciationAsset extends  IndustrialAsset {
    public LinearDepreciationAsset(String name, double initialCost, int usefulLifeYears) {
        super(name, initialCost, usefulLifeYears);
    }
    @Override
    public double getBookValueAfterYears(int years) {
        if (years >= usefulLifeYears) {
            return 0;
        }
        return initialCost * (1 - (double) years / usefulLifeYears);
    }
}
