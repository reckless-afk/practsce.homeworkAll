package semestr1.practice14.homework;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;

public class Task5GtaGarageAndHeistHub {


    private static String money(double value) {
        return "$" + String.format(Locale.US, "%,.2f", value).replace(',', ' ');
    }

    private static void park(LosSantosGarage<String, Vehicle> hub, Vehicle v, District district) {
        hub.parkVehicle(v.getLicensePlate(), v, district);
        System.out.printf("  + %-15s%s | %-14s | %-23s | %d км/год | Міцність: %-4s | %s%s%n",
                "[" + district + "]",
                v.getLicensePlate(),
                v.getVehicleClass(),
                v.getModel(),
                v.getEffectiveTopSpeed(),
                v.getDurability() + "%",
                money(v.calculateMarketValue()),
                v.isWanted() ? " [WANTED!]" : "");
    }

    private static void printRanking(TreeMap<Integer, String> ranking, String indent) {
        int place = 1;
        for (Map.Entry<Integer, String> e : ranking.entrySet()) {
            System.out.println(indent + "#" + place + " | " + e.getKey() + " км/год — " + e.getValue());
            place++;
        }
    }

    public static void main(String[] args) {
        LosSantosGarage<String, Vehicle> hub = new LosSantosGarage<>();

        System.out.println("================ 🏎️ GTA: ЛОС-САНТОС — ГАРАЖ ТА ХАБ ПОГРАБУВАНЬ 🏎️ ================");


        System.out.println("[1. ПАРКУВАННЯ 5 АВТО У LINKEDHASHMAP ТА ОБЛІК ПО РАЙОНАХ В ENUMMAP]:");
        park(hub, new SportsCar("LS-001", "Pfister Comet SR", 1_145_000.0, 290, 95, false, 15),
                District.VINEWOOD);
        park(hub, new ArmoredVehicle("LS-002", "Karin Kuruma (Armored)", 698_000.0, 235, 100, false, 4),
                District.DOWNTOWN);
        park(hub, new SportsCar("LS-003", "Pegassi Zentorno", 725_000.0, 310, 0, false, 20),
                District.DEL_PERRO);
        park(hub, new ArmoredVehicle("LS-004", "HVY Insurgent Pick-Up", 1_795_000.0, 210, 88, true, 5),
                District.GROVE_STREET);
        park(hub, new SportsCar("LS-005", "Grotti Itali GTO", 1_965_000.0, 318, 100, false, 10),
                District.VINEWOOD);


        System.out.println("\n[2. МИТТЄВИЙ ПОШУК ЗА НОМЕРОМ (O(1)) ТА ТЮНІНГ У LOS SANTOS CUSTOMS]:");
        Vehicle found = hub.findByPlate("LS-001");
        System.out.println("  🔍 Знайдено за O(1): " + found.getLicensePlate() + " -> " + found.getModel()
                + " (поточна швидкість: " + found.getEffectiveTopSpeed() + " км/год)");

        if (hub.upgradeSportsCarTurbo("LS-001", 35)) {
            System.out.println("  🔧 Встановлено турбо-тюнінг (+35 км/год) на LS-001!");
            System.out.println("     Нова ефективна швидкість: " + found.getEffectiveTopSpeed()
                    + " км/год | Нова вартість: " + money(found.calculateMarketValue()));
        }

        System.out.println("\n  🏁 Динамічний рейтинг швидкості ДО зачистки — getTopSpeedRanking() (TreeMap, reverseOrder):");
        printRanking(hub.getTopSpeedRanking(), "     ");


        System.out.println("\n[3. КОНФІСКАЦІЯ РОЗБИТИХ ТА РОЗШУКУВАНИХ АВТО ЧЕРЕЗ ITERATOR.REMOVE()]:");
        int removed = hub.confiscateDestroyedOrWanted();
        System.out.println("  Всього видалено: " + removed + " авто | Облік районів в EnumMap оновлено!");

        System.out.println("\n[4. ФІНАЛЬНИЙ СТАН АВТОПАРКУ ПІСЛЯ ЗАЧИСТКИ]:");
        Map<String, Vehicle> snapshot = hub.getVehiclesSnapshot();
        System.out.println("  Порядок паркування в гаражі (LinkedHashMap, " + snapshot.size() + " авто):");
        int number = 1;
        for (Vehicle v : snapshot.values()) {
            System.out.printf("    %d. %s | %-14s | %-22s | %d км/год | Вартість: %s%n",
                    number, v.getLicensePlate(), v.getVehicleClass(), v.getModel(),
                    v.getEffectiveTopSpeed(), money(v.calculateMarketValue()));
            number++;
        }

        System.out.println("\n  Облік схованок по районах Лос-Сантоса (EnumMap):");
        EnumMap<District, ArrayList<String>> districts = hub.getDistrictsSnapshot();
        for (Map.Entry<District, ArrayList<String>> e : districts.entrySet()) {
            System.out.printf("    %-12s -> %d авто %s%n",
                    e.getKey(), e.getValue().size(), e.getValue());
        }

        System.out.println("\n  Актуальний рейтинг швидкості — getTopSpeedRanking() (TreeMap, O(log n)):");
        printRanking(hub.getTopSpeedRanking(), "    ");

        System.out.println("\n  💰 Поліморфна загальна вартість готового до пограбування автопарку: "
                + money(hub.calculateTotalFleetValue()));
        System.out.println("===================================================================================");
    }
}
