package semestr1.practice14.homework;

public abstract class Vehicle {
    private final String licensePlate;
    private final String model;
    private final double basePrice;
    private final int topSpeed;
    private final int durability;
    private final boolean wanted;

    public Vehicle(String licensePlate, String model, double basePrice,
                   int topSpeed, int durability, boolean wanted) {
        if (licensePlate == null || licensePlate.isEmpty()) {
            throw new IllegalArgumentException("Номерний знак не може бути порожнім");
        }
        if (basePrice <= 0 || topSpeed <= 0) {
            throw new IllegalArgumentException("Ціна та швидкість мають бути додатними");
        }
        if (durability < 0 || durability > 100) {
            throw new IllegalArgumentException("Міцність має бути від 0 до 100");
        }
        this.licensePlate = licensePlate;
        this.model = model;
        this.basePrice = basePrice;
        this.topSpeed = topSpeed;
        this.durability = durability;
        this.wanted = wanted;
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public String getModel() {
        return model;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public int getTopSpeed() {
        return topSpeed;
    }

    public int getDurability() {
        return durability;
    }

    public boolean isWanted() {
        return wanted;
    }

    public abstract String getVehicleClass();

    public abstract int getEffectiveTopSpeed();

    public abstract double calculateMarketValue();
}
