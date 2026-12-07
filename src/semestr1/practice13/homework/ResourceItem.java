package semestr1.practice13.homework;

public class ResourceItem extends GameItem {

    public ResourceItem(String id, String name, double unitWeight) {
        super(id, name, unitWeight);
    }

    @Override
    public String getCategory() {
        return "Ресурс";
    }
}