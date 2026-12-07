package semestr1.practice13.homework;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class Task5MinecraftCraftingHub {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        PlayerInventory inventory = new PlayerInventory();


        inventory.addItem(new ResourceItem("WOOD", "Деревина", 0.5), 4);
        inventory.addItem(new ResourceItem("IRON", "Залізний злиток", 1.2), 3);
        inventory.addItem(new ResourceItem("COAL", "Вугілля", 0.3), 2);

        Recipe sword = new Recipe("R-SWORD", new CraftedItem("SWORD", "Залізний меч", 2.0, 45));
        sword.addIngredient("IRON", 2);
        sword.addIngredient("WOOD", 1);

        Recipe torch = new Recipe("R-TORCH", new CraftedItem("TORCH", "Смолоскип", 0.4, 10));
        torch.addIngredient("COAL", 2);
        torch.addIngredient("WOOD", 1);

        inventory.registerRecipe(sword);
        inventory.registerRecipe(torch);

        System.out.println("================ ⛏️ MINECRAFT: ІНВЕНТАР ТА КРАФТ-СТІЛ ⛏️ ================");

        System.out.println("--- 1. Крафт предметів ---");
        inventory.craft("R-SWORD");
        inventory.craft("R-SWORD"); // заліза вже не вистачить
        inventory.craft("R-TORCH");

        System.out.println("\n--- 2. Очищення порожніх слотів через Iterator ---");
        inventory.cleanEmptySlots();

        System.out.println("\n--- 3. Стан інвентаря ---");
        inventory.printState();

        System.out.println("\n--- 4. Вага за категоріями (HashMap) ---");
        HashMap<String, Double> weights = inventory.getWeightByCategory();
        double total = 0;
        for (Map.Entry<String, Double> e : weights.entrySet()) {
            System.out.printf("  • %-12s %.2f кг%n", e.getKey() + ":", e.getValue());
            total += e.getValue();
        }
        System.out.printf("  🎒 Загальна вага рюкзака: %.2f кг%n", total);
        System.out.println("========================================================================");
    }
}
