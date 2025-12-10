package mypokemons;

import movies.Mesprit.*;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Mesprit extends Pokemon {
    public Mesprit (String name, int level) {
        super (name,level);
        setType(Type.PSYCHIC);
        setStats(80, 105,105,105,105,80);
        Thunder thunder = new Thunder(110,70);
        Swift swift = new Swift(60,Double.POSITIVE_INFINITY);
        Extrasensory extrasensory = new Extrasensory(80,100);
        EnergyBall energyball = new EnergyBall(90,100);
        setMove(thunder,swift,extrasensory,energyball);
    }
}
