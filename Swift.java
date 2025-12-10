package movies.Mesprit;

import ru.ifmo.se.pokemon.SpecialMove;
import ru.ifmo.se.pokemon.Type;

public class Swift extends SpecialMove {
    public Swift(double pow, double acc) {
        super(Type.DARK,60, Double.POSITIVE_INFINITY);
    }
    @Override
    protected String describe() {
        return "использует Swift";
    }
}
