package semestr1.practice10.homework;

public abstract class AbstractMonster {
    private final String name;
    private final String bestiaryCategory;
    protected int hp;
    protected final int maxHp;

    public AbstractMonster(String name, String bestiaryCategory, int hp) {
        this.name = name;
        this.bestiaryCategory = bestiaryCategory;
        this.hp = hp;
        this.maxHp = hp;
    }

    public String getName() {
        return name;
    }

    public String getBestiaryCategory() {
        return bestiaryCategory;
    }

    public abstract int calculateMonsterAttack();


    public abstract String getBattleCry();

    boolean isAlive = true;

    public final boolean isAlive() {
        return hp > 0;
    }
    public void receiveDamage(int dmg){
        hp -= dmg;

        if (hp < 0) {
            hp = 0;
            System.out.println("СМЕРТЬ");
        }
    }
@Override
public String toString() {
    int bars = (int) ((double) hp / maxHp * 20);

    String healthBar = "";

    for (int i = 0; i < 20; i++) {
        if (i < bars) {
            healthBar += "█";
        } else {
            healthBar += "-";
        }
    }

    return "Монстр: " + name +
            "\nКатегорія: " + bestiaryCategory +
            "\nЗдоров'я: " + hp + "/" + maxHp +
            "\n[" + healthBar + "]";
}
}
