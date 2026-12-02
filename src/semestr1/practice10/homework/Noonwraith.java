package semestr1.practice10.homework;

public class Noonwraith extends AbstractMonster implements SpectralPhantom {
    private boolean incorporeal = true;
    public Noonwraith(String name, String category, int hp) {
        super(name, category, hp);
    }
    @Override
    public int calculateMonsterAttack() {
        return 60;
    }
    @Override
    public String getBattleCry() {
        return "Ааааууу...";
    }
    @Override
    public boolean isIncorporeal() {
        return incorporeal;

    }
    @Override
    public void bindWithYrdenSign() {
        incorporeal = false;
    }
}