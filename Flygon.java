package mypokemons;

import movies.Flygon.FeintAttack;
import movies.Trapinch.Confide;
import movies.Trapinch.MudSlap;
import movies.Vibrava.BugBuzz;
import ru.ifmo.se.pokemon.*;

public class Flygon extends Pokemon {
    public Flygon (String name, int level) {
        super(name,level);
        setType(Type.GROUND, Type.DRAGON);
        setStats(80,100,80,80,80,100);
        Confide confide = new Confide(0,0);
        MudSlap mudslap = new MudSlap(20,100);
        BugBuzz bugbuzz = new BugBuzz(90,100);
        FeintAttack feintattack = new FeintAttack(60,Double.POSITIVE_INFINITY);
        setMove(confide,mudslap,bugbuzz,feintattack);
    }
}
