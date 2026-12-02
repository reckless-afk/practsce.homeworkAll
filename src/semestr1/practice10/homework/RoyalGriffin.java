package semestr1.practice10.homework;

public class RoyalGriffin extends AbstractMonster implements FlyingMonster {
    private boolean airborne = true;

    public RoyalGriffin(String name, String category, int hp){
        super(name, category, hp);

    }
    @Override
    public int calculateMonsterAttack() {
        return 80;
    }

    @Override
    public boolean isAirborne() {
        return airborne;
    }
    @Override
    public String getBattleCry() {
        return "Ррррааа!";
    }

    @Override
    public void knockDownToGround(){
        airborne = false;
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


