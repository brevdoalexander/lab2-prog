package movies.Mesprit;

import ru.ifmo.se.pokemon.*;

public class EnergyBall extends SpecialMove {
    public EnergyBall(double pow, double acc) {
        super(Type.GRASS ,90,100);
    }
    @Override
    protected void applyOppEffects(Pokemon p) {
        double r = Math.random();
        if (r <= 0.1) {
            p.setMod(Stat.SPECIAL_DEFENSE,-1);
        }
    }
    @Override
    protected String describe() {
        return "использует EnergyBall";
    }
}
