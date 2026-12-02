package semestr1.practice10.homework;

import semestr1.practice9.HighSecuritySafe;

public class HigherVampire extends AbstractMonster implements RegeneratingMonster, FlyingMonster {
    private boolean airborne = true;
    private boolean regenBlocked = false;

    public HigherVampire(String name, String category, int hp) {
        super(name, category, hp);
    }

    @Override
    public int calculateMonsterAttack() {
        return 120;
    }

    @Override
    public String getBattleCry() {
        return "Кров... Мені потрібна кров!";
    }

    @Override
    public boolean isAirborne() {
        return airborne;
    }

    @Override
    public void knockDownToGround() {
        airborne = false;
    }

    @Override
    public int regenerateHealth() {
        if (regenBlocked) {
            return 0;
        }
        hp = hp + 120;
        if (hp > maxHp) {
            hp = maxHp;
        }
        return 120;
    }

    @Override
    public void applyMoonDustBomb() {
        regenBlocked = true;
    }

    @Override
    public void receiveDamage(int dmg) {
        if (airborne) {
            super.receiveDamage(dmg / 2);
        } else {
            super.receiveDamage(dmg);
        }
    }
}

