package semestr1.practice10.homework;

public final class AncientLeshen extends AbstractMonster implements RegeneratingMonster {
    private boolean regenBlocked = false;

    public AncientLeshen(String name, String category, int hp) {
        super(name, category, hp);
    }

    // ===== з AbstractMonster =====
    @Override
    public int calculateMonsterAttack() {
        return 100;
    }

    @Override
    public String getBattleCry() {
        return "Ви хто такі? Я вас не кликав!...";
    }

    // ===== з RegeneratingMonster =====
    @Override
    public int regenerateHealth() {
        if (regenBlocked) {
            return 0;
        }
        hp = hp + 80;
        if (hp > maxHp) {
            hp = maxHp;
        }
        return 80;
    }

    @Override
    public void applyMoonDustBomb() {
        regenBlocked = true;
    }
}

