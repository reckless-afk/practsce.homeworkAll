package semestr1.practice14.homework;

public class SportsCar extends Vehicle {
    private int turboBonus;

    public SportsCar(String licensePlate, String model, double basePrice,
                     int topSpeed, int durability, boolean wanted, int turboBonus) {
        super(licensePlate, model, basePrice, topSpeed, durability, wanted);
        if (turboBonus < 0) {
            throw new IllegalArgumentException("Бонус турбо не може бути від'ємним");
        }
        this.turboBonus = turboBonus;
    }

    public void installTurboUpgrade(int extraSpeed) {
        if (extraSpeed > 0) {
            turboBonus += extraSpeed;
        }
    }

    @Override
    public String getVehicleClass() {
        return "SportsCar";
    }

    @Override
    public int getEffectiveTopSpeed() {
        return getTopSpeed() + turboBonus;
    }

    @Override
    public double calculateMarketValue() {
        return getBasePrice() + turboBonus * 1500.0;
    }
}