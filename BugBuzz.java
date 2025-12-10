package movies.Vibrava;

import ru.ifmo.se.pokemon.*;

public class BugBuzz extends SpecialMove {
    public BugBuzz(double pow, double acc) {
        super(Type.BUG, 90,100);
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
        return "использует BugBuzz";
    }
}
