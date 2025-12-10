package movies.Flygon;

import ru.ifmo.se.pokemon.Effect;
import ru.ifmo.se.pokemon.PhysicalMove;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class FeintAttack extends PhysicalMove {
    public FeintAttack(double pow, double acc) {
        super(Type.DARK,60, Double.POSITIVE_INFINITY);
    }
    @Override
    protected String describe() {
        return "использует FeinAttack";
    }
}
