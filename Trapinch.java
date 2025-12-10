package mypokemons;

import movies.Trapinch.Confide;
import movies.Trapinch.MudSlap;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Trapinch extends Pokemon {
    public Trapinch (String name, int level) {
        super(name,level);
        setType(Type.GROUND);
        setStats(45,100,45,45,45,10);
        Confide confide = new Confide(0,0);
        MudSlap mudslap = new MudSlap(20,100);
        setMove(confide,mudslap);
    }
}
