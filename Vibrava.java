package mypokemons;

import movies.Trapinch.Confide;
import movies.Trapinch.MudSlap;
import movies.Vibrava.BugBuzz;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Vibrava extends Pokemon {
    public Vibrava (String name, int level) {
        super(name, level);
        setType(Type.GROUND, Type.DRAGON);
        setStats(50,70,50,50,50,70);
        Confide confide = new Confide(0,0);
        MudSlap mudslap = new MudSlap(20,100);
        BugBuzz bugbuzz = new BugBuzz(90,100);
        setMove(confide,mudslap,bugbuzz);
    }
}
