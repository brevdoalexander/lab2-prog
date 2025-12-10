package movies.Golduck;

import ru.ifmo.se.pokemon.*;



public class AquaJet extends PhysicalMove {
    public AquaJet (double pow, double acc, int priority) {

        super(Type.NORMAL, 40,100);
    }
    @Override
    protected String describe() {
        return "использует AquaJet";
    }
}
