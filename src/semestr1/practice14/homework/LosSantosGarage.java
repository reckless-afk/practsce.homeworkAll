package semestr1.practice14.homework;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;

public class LosSantosGarage<K, T extends Vehicle> {
    private final LinkedHashMap<K, T> vehiclesByPlate = new LinkedHashMap<>();
    private final EnumMap<District, ArrayList<K>> districtSafehouses = new EnumMap<>(District.class);

    public LosSantosGarage() {
        for (District d : District.values()) {
            districtSafehouses.put(d, new ArrayList<>());
        }
    }

    public void parkVehicle(K plateKey, T vehicle, District district) {
        if (plateKey == null || vehicle == null || district == null) {
            throw new IllegalArgumentException("Номер, авто та район не можуть бути null");
        }
        if (vehiclesByPlate.containsKey(plateKey)) {
            throw new IllegalArgumentException("Авто з номером " + plateKey + " вже у гаражі");
        }
        vehiclesByPlate.put(plateKey, vehicle);
        districtSafehouses.get(district).add(plateKey);
    }

    public T findByPlate(K plateKey) {
        return vehiclesByPlate.get(plateKey);
    }

    public boolean upgradeSportsCarTurbo(K plateKey, int extraSpeed) {
        T vehicle = vehiclesByPlate.get(plateKey);
        if (vehicle instanceof SportsCar sc) {
            sc.installTurboUpgrade(extraSpeed);
            return true;
        }
        return false;
    }


    public TreeMap<Integer, String> getTopSpeedRanking() {
        TreeMap<Integer, String> speedTable = new TreeMap<>(Collections.reverseOrder());
        for (T v : vehiclesByPlate.values()) {
            speedTable.put(v.getEffectiveTopSpeed(), v.getLicensePlate() + " (" + v.getModel() + ")");
        }
        return speedTable;
    }

    public int confiscateDestroyedOrWanted() {
        int removed = 0;
        Iterator<Map.Entry<K, T>> it = vehiclesByPlate.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<K, T> entry = it.next();
            K key = entry.getKey();
            T v = entry.getValue();
            boolean destroyed = v.getDurability() == 0;

            if (destroyed || v.isWanted()) {
                if (destroyed) {
                    System.out.println("  🚨 [Iterator.remove] Списано розбите авто (міцність 0%): "
                            + v.getLicensePlate() + " (" + v.getModel() + ")");
                } else {
                    System.out.println("  🚔 [Iterator.remove] Конфісковано авто в розшуку LSPD:   "
                            + v.getLicensePlate() + " (" + v.getModel() + ")");
                }
                it.remove();

                for (ArrayList<K> plates : districtSafehouses.values()) {
                    plates.remove(key);
                }
                removed++;
            }
        }
        return removed;
    }

    public double calculateTotalFleetValue() {
        double sum = 0;
        for (T v : vehiclesByPlate.values()) {
            sum += v.calculateMarketValue();
        }
        return sum;
    }

    public Map<K, T> getVehiclesSnapshot() {
        return new LinkedHashMap<>(vehiclesByPlate);
    }

    public EnumMap<District, ArrayList<K>> getDistrictsSnapshot() {
        EnumMap<District, ArrayList<K>> copy = new EnumMap<>(District.class);
        for (Map.Entry<District, ArrayList<K>> e : districtSafehouses.entrySet()) {
            copy.put(e.getKey(), new ArrayList<>(e.getValue()));
        }
        return copy;
    }
}
