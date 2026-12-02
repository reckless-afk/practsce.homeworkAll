package semestr1.practice10;

public class BatteryCell implements EnergyConvertible{
    private final double JOULES_PER_WH = 3_600.0;
    private final double capacityWh;

    public BatteryCell(double capacityWh) {
        if (capacityWh < 0) {
            throw new IllegalArgumentException("Ємність не може бути від'ємною: " + capacityWh);
        }
        this.capacityWh = capacityWh;
    }
    @Override
    public double getEnergyJoules() {
        return capacityWh * JOULES_PER_WH;
    }

    public double getCapacityWh() {
        return capacityWh;
    }

    @Override
    public String toString() {
        return String.format("BatteryCell[%.2f Вт·год]", capacityWh);
    }
}

