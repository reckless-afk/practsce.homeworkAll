package semestr1.practice13.homework;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class PlayerInventory {

    private final HashMap<String, GameItem> catalog = new LinkedHashMap<>();
    private final HashMap<String, Integer> quantities = new LinkedHashMap<>();
    private final HashMap<String, Recipe> recipes = new HashMap<>();

    public void addItem(GameItem item, int count) {
        if (item == null || count <= 0) {
            return;
        }
        catalog.put(item.getId(), item);
        quantities.put(item.getId(), quantities.getOrDefault(item.getId(), 0) + count);
    }

    public void registerRecipe(Recipe recipe) {
        if (recipe != null) {
            recipes.put(recipe.getCode(), recipe);
        }
    }


    private String findMissing(Recipe recipe) {
        for (Map.Entry<String, Integer> e : recipe.getIngredientsCopy().entrySet()) {
            int have = quantities.getOrDefault(e.getKey(), 0);
            if (have < e.getValue()) {
                return e.getKey() + " залишилось " + have + ", потрібно " + e.getValue();
            }
        }
        return null;
    }

    public boolean canCraft(String recipeId) {
        Recipe recipe = recipes.get(recipeId);
        return recipe != null && findMissing(recipe) == null;
    }

    public boolean craft(String recipeId) {
        Recipe recipe = recipes.get(recipeId);
        if (recipe == null) {
            System.out.println("  ❌ Невідомий рецепт: " + recipeId);
            return false;
        }


        String missing = findMissing(recipe);
        if (missing != null) {
            System.out.println("  ❌ Неможливо скрафтити " + recipeId
                    + ": не вистачає ресурсів (" + missing + ")");
            return false;
        }

        StringBuilder spent = new StringBuilder();
        for (Map.Entry<String, Integer> e : recipe.getIngredientsCopy().entrySet()) {
            quantities.put(e.getKey(), quantities.get(e.getKey()) - e.getValue());
            if (spent.length() > 0) {
                spent.append(", ");
            }
            spent.append(e.getKey()).append(" x").append(e.getValue());
        }

        CraftedItem result = recipe.getResult();
        addItem(result, 1);
        System.out.println("  ✅ Скрафчено: " + result.getName()
                + " [Сила: " + result.getPower() + "] (витрачено " + spent + ")");
        return true;
    }

    public int cleanEmptySlots() {
        ArrayList<String> cleaned = new ArrayList<>();
        Iterator<Map.Entry<String, Integer>> it = quantities.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() <= 0) {
                cleaned.add(entry.getKey() + " -> " + entry.getValue());
                it.remove();
            }
        }
        System.out.println("  🗑️ Очищено порожніх слотів: " + cleaned.size()
                + (cleaned.isEmpty() ? "" : " (" + String.join(", ", cleaned) + ")"));
        return cleaned.size();
    }

    public HashMap<String, Double> getWeightByCategory() {
        HashMap<String, Double> result = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> e : quantities.entrySet()) {
            GameItem item = catalog.get(e.getKey());
            if (item == null) {
                continue;
            }
            double weight = item.getUnit() * e.getValue();
            result.put(item.getCategory(), result.getOrDefault(item.getCategory(), 0.0) + weight);
        }
        return result;
    }

    public void printState() {
        for (Map.Entry<String, Integer> e : quantities.entrySet()) {
            GameItem item = catalog.get(e.getKey());
            System.out.printf("  • %-14s%-17s%d шт. (%.2f кг)%n",
                    "[" + item.getCategory() + "]",
                    item.getName() + ":",
                    e.getValue(),
                    item.getUnit() * e.getValue());
        }
    }
}
