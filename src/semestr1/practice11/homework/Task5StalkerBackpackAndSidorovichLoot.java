package semestr1.practice11.homework;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;

public class Task5StalkerBackpackAndSidorovichLoot {
    public static final double MAX_SAFE_RADIATION = 50.0;

    public static void main(String[] args) {
        var backpack = new ArrayList<Artifact>();
        backpack.add(new Artifact("Бенгальський вогонь", 9500, 14.5));
        backpack.add(new Artifact("Фоняча Пустушка", 0, 92.0));
        backpack.add(new Artifact("Крівник", 18500, 26.0));
        backpack.add(new Artifact("Аномальний Шлак", 1200, 135.4));
        backpack.add(new Artifact("Виверт", 11000, 18.0));
        backpack.add(new Artifact("Іржава Пустушка", 500, 78.5));
        backpack.add(new Artifact("Компас", 45000, 32.0));
        System.out.println("================ ☢️ S.T.A.L.K.E.R. 2: РЕЙД ДИКИМ СХОДОМ ЗОНИ ТА ЛАВКА СИДОРОВИЧА ☢️ ================");
        System.out.println("Сталкер: Скіф | Маршрут: Дикий Схід Зони -> Бункер Сидоровича | Допустима норма радіації: "
                + MAX_SAFE_RADIATION + " мкЗв/год");
        System.out.println();
        System.out.println("[1. ВМІСТ РЮКЗАКА ПІСЛЯ ВИЛАЗКИ (ДО ЧИСТКИ — " + backpack.size() + " об'єктів у ArrayList)]:");
        for (int i = 0; i < backpack.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + backpack.get(i));
        }
        double totalRadiation = 0;
        for (Artifact art : backpack) {
            totalRadiation += art.getRadiationLevel();
        }
        System.out.println("Стан рюкзака до чистки: " + backpack.size()
                + " шт. | Радіаційний фон: " + totalRadiation + " мкЗв/год");
        System.out.println();
        System.out.println("[2. ДЕЗАКТИВАЦІЯ ТА ВІДСІЮВАННЯ ПУСТУШОК ЧЕРЕЗ ITERATOR]:");
        demonstrateFailFast(backpack);
        int removed = purgeRadioactiveDudsWithIterator(backpack, MAX_SAFE_RADIATION);
        System.out.println("Вилучено пустушок: " + removed + " | Залишилось: " + backpack.size());


        ArrayList<Artifact> leadSpecialContainer = new ArrayList<>();
        ArrayList<Artifact> standardBeltContainer = new ArrayList<>();
        for (Artifact art : backpack)
            if (art.getCostKarbovanets() >= 15000) {
                leadSpecialContainer.add(art);
            } else {
                standardBeltContainer.add(art);
            }


        System.out.println();
        System.out.println("[3. КОНТЕЙНЕРИ АРТЕФАКТІВ ТА РАНЖУВАННЯ ЗНАХІДОК ДЛЯ СИДОРОВИЧА]:");
        System.out.println("  🛡️ Свинцевий спецконтейнер (>= 15 000 крб, " + leadSpecialContainer.size() + " шт.): " + leadSpecialContainer);
        System.out.println("  🎒 Стандартний контейнер   (<  15 000 крб, " + standardBeltContainer.size() + " шт.): " + standardBeltContainer);
        ArrayList<Artifact> status = new ArrayList<>();
        ArrayList<Artifact> copy = new ArrayList<>(backpack);
        while (copy.size() > 0) {
            int krahi = 0;
            for (int i = 1; i < copy.size(); i++) {
                if (copy.get(i).getCostKarbovanets() > copy.get(krahi).getCostKarbovanets()) {
                    krahi = i;
                }
            }
            status.add(copy.get(krahi));
            copy.remove(krahi);
        }
        int totalCost = 0;
        int maxCost = Integer.MIN_VALUE;
        Artifact topArtifact = null;
        for (Artifact art : backpack) {
            totalCost += art.getCostKarbovanets();
            if (art.getCostKarbovanets() > maxCost) {
                maxCost = art.getCostKarbovanets();
                topArtifact = art;
            }
        }
        System.out.println();
        System.out.println("  📋 Фінальний чек та ранжований список хабару у Сидоровича:");
        for (int i = 0; i < status.size(); i++) {
            Artifact art = status.get(i);
            System.out.println("    #" + (i + 1) + ". '" + art.getName() + "' — "
                    + art.getCostKarbovanets() + " крб (Фон: " + art.getRadiationLevel() + " мкЗв/год)");
        }
        System.out.println("---------------------------------------------------------------------------------------------------");
        System.out.println("  👑 Найдорожчий артефакт рейду: '" + topArtifact.getName() + "' (" + maxCost + " крб)");
        System.out.println("  💰 ПІДСУМКОВА ВАРТІСТЬ ЧИСТОГО ХАБАРУ: " + totalCost + " крб");
        System.out.println("  💬 Сидорович: «Непоганий улов із Дикого Сходу, Скіфе! Добре, що радіоактивні пустушки відсіяв — тримай свої "
                + totalCost + " карбованців!»");
        System.out.println("===================================================================================================");

    }


    public static void demonstrateFailFast(List<Artifact> backpack) {
        List<Artifact> copy = new ArrayList<>(backpack);

        try {
            for (Artifact a : copy) {
                if (a.isRadioactiveDud(MAX_SAFE_RADIATION)) {
                    copy.remove(a);
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Помилка перехоплена! Видаляти в for-each не можна.");

        }
    }

    public static int purgeRadioactiveDudsWithIterator(List<Artifact> backpack, double maxSafeRadiation) {
        Iterator<Artifact> iterator = backpack.iterator();
        int removedDuds = 0;
        while (iterator.hasNext()) {
            Artifact current = iterator.next();
            if (current.getRadiationLevel() > maxSafeRadiation || current.getCostKarbovanets() <= 0) {
                System.out.println("  ☢️ [Iterator.remove] Викинуто небезпечну пустушку: "
                        + current.getName() + " (Радіація: " + current.getRadiationLevel() + " мкЗв/год)");
                iterator.remove(); // Безпечне видалення зі списку під час обходу!
                removedDuds++;
            }
        }
        return removedDuds;
    }


}


