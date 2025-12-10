package movies.Mesprit;

import ru.ifmo.se.pokemon.Effect;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.SpecialMove;
import ru.ifmo.se.pokemon.Type;

public class Extrasensory extends SpecialMove {
    public Extrasensory(double pow, double acc) {
        super(Type.PSYCHIC ,80,100);
    }
    @Override
    protected void applyOppEffects(Pokemon p) {
        double r = Math.random();
        if (r <= 0.1) {
            Effect.flinch(p);
        }
    }

    @Override
    protected String describe() {
        return "использует Extrasensory";
    }
}
