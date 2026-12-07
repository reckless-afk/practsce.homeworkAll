package semestr1.practice12.homework;

public class Detector extends ZoneItem {
    private final int batteryPercent;

    public Detector(String id, String name, double weightKg, int batteryPercent) {
        super(id, name, weightKg);
        if (batteryPercent < 0 || batteryPercent > 100) {
            throw new IllegalArgumentException("Заряд батареї має бути від 0 до 100");
        }
        this.batteryPercent = batteryPercent;
    }

    public int getBatteryPercent() {
        return batteryPercent;
    }

    @Override
    public String getItemType() {
        return "Детектор";
    }

    @Override
    public boolean isUsable() {
        return batteryPercent > 0;
    }

    @Override
    public String getBrokenReason() {
        return "непридатний: батарея " + batteryPercent + "%";
    }
}