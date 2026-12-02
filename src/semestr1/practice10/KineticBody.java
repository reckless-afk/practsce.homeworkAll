package semestr1.practice10;

public class KineticBody implements EnergyConvertible {
    private final double kg;
    private final double velocity;

    public KineticBody(double kg,double velocity){
        if (kg <= 0) {
            throw new IllegalArgumentException("Маса має бути додатною: " + kg);
        }
        if (Math.abs(velocity) >= SPEED_OF_LIGHT) {
            throw new IllegalArgumentException(
                    "Швидкість має бути меншою за швидкість світла: " + velocity);
        }
        this.kg = kg;
        this.velocity = velocity;
    }
    @Override
    public double getEnergyJoules(){
        return 0.5 * kg * velocity * velocity;
    }
    public double getKg() {
        return kg;
    }
    public double getVelocity() {
        return velocity;
    }
    @Override
    public String toString() {
        return "KineticBody: масса = " + kg + " кг, скорость = " + velocity + " м/с";
    }
}
