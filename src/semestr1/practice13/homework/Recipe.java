package semestr1.practice13.homework;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class Recipe {
    private final String code;
    private final CraftedItem result;

    private final HashMap<String, Integer> required = new LinkedHashMap<>();

    public Recipe(String recipeId, CraftedItem result) {
        this.code = recipeId;
        this.result = result;
    }

    public void addIngredient(String itemId, int qty) {
        if (qty > 0) {
            required.put(itemId, required.getOrDefault(itemId, 0) + qty);
        }
    }

    public String getCode() {
        return code;
    }

    public CraftedItem getResult() {
        return result;
    }

    public HashMap<String, Integer> getIngredientsCopy() {
        return new LinkedHashMap<>(required);
    }
}
