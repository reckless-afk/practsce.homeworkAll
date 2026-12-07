package semestr1.practice13.homework;

public abstract class GameItem {
    private final String id;
    private final String name;
    private final double unit;

    public GameItem(String id, String name, double unitWeight) {
        if (unitWeight <= 0) {
            throw new IllegalArgumentException("Вага предмета має бути більшою за 0");
        }
        this.id = id;
        this.name = name;
        this.unit = unitWeight;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getUnit() {
        return unit;
    }

    public abstract String getCategory();
}
