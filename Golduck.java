package mypokemons;

import movies.Golduck.AquaJet;
import movies.Psyduck.*;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Golduck extends Pokemon {
    public Golduck (String name, int level) {
        super(name,level);
        setType(Type.WATER);
        setStats(80,82,78,95,80,85);
        Scratch scratch = new Scratch(40,100);
        Blizzard blizzard = new Blizzard(110,70);
        TailWhip tailwhip = new TailWhip(0,100);
        AquaJet aquajet = new AquaJet(40,100,+1);
        setMove(scratch,blizzard,tailwhip,aquajet);
    }
}
