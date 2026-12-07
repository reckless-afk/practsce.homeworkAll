package semestr1.practice12.homework;
import java.util.HashSet;
import java.util.Locale;
    public class Task5StalkerInventorySim {

        public static void main(String[] args) {
            Locale.setDefault(Locale.US); // щоб числа виводились з крапкою

            HashSet<String> skifLocations = new HashSet<>();
            skifLocations.add("Залісся");
            skifLocations.add("Кордон");
            skifLocations.add("Звалище");
            skifLocations.add("Янтар");

            Stalker skif = new Stalker("Скіф", skifLocations);

            System.out.println("================ ☢️ S.T.A.L.K.E.R. 2: СПОРЯДЖЕННЯ СТАЛКЕРА ☢️ ================");
            System.out.println("Сталкер: " + skif.getCallSign() + " | Максимум слотів на поясі: " + skif.getMaxBeltSlots());

            // 1. пояс
            System.out.println("\n--- 1. Пояс артефактів (HashSet) ---");
            Artifact[] artifacts = {
                    new Artifact("ART-1", "Медуза", 0.4, -2.0, 15),
                    new Artifact("ART-2", "Душа", 0.5, 3.5, 25),
                    new Artifact("ART-1", "Медуза", 0.4, -2.0, 15),
                    new Artifact("ART-3", "Компас", 0.6, 2.5, 40)
            };

            for (Artifact art : artifacts) {
                boolean alreadyOnBelt = skif.hasArtifact(art);
                if (skif.equipArtifact(art)) {
                    System.out.printf("  ✅ Надіто: %-6s [%.1f кг | Радіація: %+.1f мЗв/хв | Захист: +%d%%]%n",
                            art.getName(), art.getWeightKg(), art.getRadiation(), art.getProtection());
                } else if (alreadyOnBelt) {
                    System.out.println("  ⚠️ Відхилено (дублікат!): " + art.getName()
                            + " (" + art.getId() + ") вже є на поясі!");
                } else {
                    System.out.println("  ⚠️ Відхилено (пояс заповнений): " + art.getName());
                }
            }

            // 2. рюкзак
            System.out.println("\n--- 2. Ревізія рюкзака через Iterator.remove() ---");
            Medkit usualMedkit = new Medkit("MED-1", "Звичайна аптечка", 0.3, 1);
            usualMedkit.use(); // використали єдиний заряд

            skif.addToBackpack(usualMedkit);
            skif.addToBackpack(new Medkit("MED-2", "Армійська аптечка", 0.4, 2));
            skif.addToBackpack(new Detector("DET-1", "Детектор Відгук", 0.5, 0));
            skif.addToBackpack(new Detector("DET-2", "Детектор Велес", 0.7, 85));

            int removed = skif.cleanBackpack();
            System.out.println("  Підсумок ревізії: видалено " + removed
                    + " предмети, у рюкзаку залишилось " + skif.getBackpackCopy().size() + ".");

            // 3. стан
            System.out.println("\n--- 3. Загальний стан сталкера ---");
            System.out.printf("  • Пояс: %d артефакти | Сумарний захист: %d%% | Радіація: %+.2f мЗв/хв%n",
                    skif.getBeltSize(), skif.getTotalProtection(), skif.getNetRadiation());

            StringBuilder sb = new StringBuilder();
            for (ZoneItem item : skif.getBackpackCopy()) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                if (item instanceof Medkit) {
                    sb.append(item.getName()).append(" (").append(((Medkit) item).getUsesLeft()).append(" заряди)");
                } else if (item instanceof Detector) {
                    sb.append(item.getName()).append(" (").append(((Detector) item).getBatteryPercent()).append("%)");
                } else {
                    sb.append(item.getName());
                }
            }
            System.out.println("  • Рюкзак: " + sb);
            System.out.printf("  • Загальна вага спорядження: %.2f кг%n", skif.getTotalWeightKg());

            // 4. КПК
            System.out.println("\n--- 4. Синхронізація КПК (HashSet) ---");
            HashSet<String> allyLocations = new HashSet<>();
            allyLocations.add("Залісся");
            allyLocations.add("Янтар");
            allyLocations.add("Росток");
            allyLocations.add("Прип'ять");

            HashSet<String> mine = skif.getVisitedLocationsCopy();
            System.out.println("  Локації Скіфа [" + mine.size() + "]:          " + mine);
            System.out.println("  Локації союзника [" + allyLocations.size() + "]:       " + allyLocations);
            System.out.println("  Спільні локації (A ∩ B):    " + skif.getCommonLocations(allyLocations));
            System.out.println("  Нові цілі розвідки (B \\ A): " + skif.getNewLocationsFromAlly(allyLocations));
            System.out.println("==============================================================================");
        }
    }

