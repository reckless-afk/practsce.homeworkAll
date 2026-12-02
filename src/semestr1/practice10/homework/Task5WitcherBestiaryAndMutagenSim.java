package semestr1.practice10.homework;

public class Task5WitcherBestiaryAndMutagenSim {
    public static void main(String[] args) {
        System.out.println("========== ВІДЬМАК 3: БЕСТІАРІЙ ТА ПОЛІМОРФНЕ ПОЛЮВАННЯ ==========");

        WitcherHunter geralt = new WitcherHunter("Ґеральт із Рівії", "Вовка", 220, 150);
        System.out.println(geralt);

        AbstractMonster[] contracts = {
                new RoyalGriffin("Королівський Грифон", "Гібриди", 400),
                new Noonwraith("Полудниця з Білого Саду", "Примари", 300),
                new HigherVampire("Вищий Вампір Детлафф", "Вампіри", 650),
                new AncientLeshen("Прадавній Лісовик", "Релікти", 800)
        };

        for (int i = 0; i < contracts.length; i++) {
            AbstractMonster monster = contracts[i];

            System.out.println();
            System.out.println("--- КОНТРАКТ №" + (i + 1) + ": " + monster.getName() + " ---");
            System.out.println("Бойовий клич: " + monster.getBattleCry());

            geralt.executeSilverStrike(monster);

            System.out.println(monster);
        }

        System.out.println("==================================================================");
    }
}

