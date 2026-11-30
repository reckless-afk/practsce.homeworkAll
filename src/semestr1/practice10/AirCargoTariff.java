package semestr1.practice10;

public class AirCargoTariff extends  ShippingTariff{
    @Override
    public double calculateCost(double weightKg, double distanceKm){
        return 45.0 * distanceKm + weightKg +500.0;
    }
}
