package semestr1.practice12.homework;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
public class Stalker {
    private static final int MAX_BELT_SLOTS = 4;
        private final String callSign;
        private final HashSet<Artifact> artifactBelt = new HashSet<>();
        private final ArrayList<ZoneItem> backpack = new ArrayList<>();
        private final HashSet<String> visitedLocations;

        public Stalker(String callSign, HashSet<String> visitedLocations) {
            this.callSign = callSign;
            // копіюємо, щоб зовнішня множина не могла змінити КПК
            this.visitedLocations = new HashSet<>(visitedLocations);
        }

        public String getCallSign() {
            return callSign;
        }

        public int getMaxBeltSlots() {
            return MAX_BELT_SLOTS;
        }

        public boolean hasArtifact(Artifact art) {
            return artifactBelt.contains(art);
        }

        public boolean equipArtifact(Artifact art) {
            if (art == null || artifactBelt.size() >= MAX_BELT_SLOTS) {
                return false;
            }
            // add() поверне false, якщо такий артефакт (за id) вже є
            return artifactBelt.add(art);
        }

        public void addToBackpack(ZoneItem item) {
            if (item != null) {
                backpack.add(item);
            }
        }

        public int cleanBackpack() {
            int removed = 0;
            Iterator<ZoneItem> it = backpack.iterator();
            while (it.hasNext()) {
                ZoneItem item = it.next();
                if (!item.isUsable()) {
                    System.out.printf("  🗑️ Викинуто %-11s %s (%s)%n",
                            "[" + item.getItemType() + "]:", item.getName(), item.getBrokenReason());
                    it.remove();
                    removed++;
                }
            }
            return removed;
        }

        public double getTotalWeightKg() {
            double sum = 0;
            for (Artifact a : artifactBelt) {
                sum += a.getWeightKg();
            }
            for (ZoneItem item : backpack) {
                sum += item.getWeightKg();
            }
            return sum;
        }

        public double getNetRadiation() {
            double sum = 0;
            for (Artifact a : artifactBelt) {
                sum += a.getRadiation();
            }
            return sum;
        }

        public int getTotalProtection() {
            int sum = 0;
            for (Artifact a : artifactBelt) {
                sum += a.getProtection();
            }
            return sum;
        }

        public int getBeltSize() {
            return artifactBelt.size();
        }

        public ArrayList<ZoneItem> getBackpackCopy() {
            return new ArrayList<>(backpack);
        }

        public HashSet<String> getVisitedLocationsCopy() {
            return new HashSet<>(visitedLocations);
        }

        // A ∩ B
        public HashSet<String> getCommonLocations(HashSet<String> ally) {
            HashSet<String> result = new HashSet<>(visitedLocations);
            result.retainAll(ally);
            return result;
        }

        // B \ A
        public HashSet<String> getNewLocationsFromAlly(HashSet<String> ally) {
            HashSet<String> result = new HashSet<>(ally);
            result.removeAll(visitedLocations);
            return result;
        }
    }

