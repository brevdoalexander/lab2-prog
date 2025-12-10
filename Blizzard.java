package movies.Psyduck;

import ru.ifmo.se.pokemon.Effect;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.SpecialMove;
import ru.ifmo.se.pokemon.Type;

public class Blizzard extends SpecialMove {
    public Blizzard(double pow, double acc) {
        super(Type.ICE, 110,40);
    }
    @Override
    protected void applyOppEffects(Pokemon p) {
        double r = Math.random();
        if (r <= 0.1) {
            Effect.freeze(p);
        }
    }

    @Override
    protected String describe() {
        return "использует Blizzard";
    }
}
