package mypokemons;

import movies.Psyduck.*;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Psyduck extends Pokemon {
    public Psyduck (String name, int level) {
        super(name,level);
        setType(Type.WATER);
        setStats(50,52,48,65,50,55);
        Scratch scratch = new Scratch(40,100);
        Blizzard blizzard = new Blizzard(110,70);
        TailWhip tailwhip = new TailWhip(0,100);
        setMove(scratch,blizzard,tailwhip);
    }
}
