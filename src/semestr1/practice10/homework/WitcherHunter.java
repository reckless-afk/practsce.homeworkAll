package semestr1.practice10.homework;

public class WitcherHunter {
    private final String name;
    private final String schoolName;
    private final int silverSwordAtk;
    private final int signIntensity;

    public WitcherHunter(String name, String schoolName, int silverSwordAtk, int signIntensity) {
        this.name = name;
        this.schoolName = schoolName;
        this.silverSwordAtk = silverSwordAtk;
        this.signIntensity = signIntensity;
    }
    public void applyBestiaryTactics(AbstractMonster target) {
        if (target instanceof SpectralPhantom sp && sp.isIncorporeal()) {
            System.out.println("[instanceof SpectralPhantom] " + name + " креслить Знак ІРДЕН! Примару матеріалізовано!");
            sp.bindWithYrdenSign();
        }
        if (target instanceof FlyingMonster fm && fm.isAirborne()) {
            System.out.println("[instanceof FlyingMonster] " + name + " складає Знак ААРД! " + target.getName() + " збито на землю!");
            fm.knockDownToGround();
        }
        if (target instanceof RegeneratingMonster rm) {
            System.out.println("[instanceof RegeneratingMonster] " + name + " підриває бомбу 'Місячний Пил'! Регенерацію заблоковано!");
            rm.applyMoonDustBomb();
        }
    }
    public final int executeSilverStrike(AbstractMonster target){
    applyBestiaryTactics(target);
    int damage = silverSwordAtk;
    target.receiveDamage(damage);
        System.out.println("[final executeSilverStrike] Срібний меч завдає"+ damage + " шкоди!");
        return damage;
    }
    @Override
    public String toString() {
        return "Мисливець: " + name + " (Школа " + schoolName
                + " | Срібний меч: " + silverSwordAtk + " ATK"
                + " | Інтенсивність Знаків: " + signIntensity + "%)";
    }
}

