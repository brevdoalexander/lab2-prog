package movies.Psyduck;

import ru.ifmo.se.pokemon.PhysicalMove;
import ru.ifmo.se.pokemon.Type;

public class Scratch extends PhysicalMove {
    public Scratch (double pow, double acc) {
        super(Type.NORMAL, 40,100);
    }
    @Override
    protected String describe() {
        return "использует Scratch";
    }
}
