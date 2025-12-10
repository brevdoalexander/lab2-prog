import mypokemons.*;

import ru.ifmo.se.pokemon.Battle;
import ru.ifmo.se.pokemon.*;

public class Program {
    public static void main(String[] args) {
        Battle b = new Battle();
        Flygon p1 = new Flygon("1", 1);
        Golduck p2 = new Golduck("2", 1);
        Mesprit p3 = new Mesprit("3", 1);
        Psyduck p4 = new Psyduck("4", 1);
        Trapinch p5 = new Trapinch("5", 1);
        Vibrava p6 = new Vibrava("6", 1);
        b.addAlly(p1);
        b.addAlly(p2);
        b.addAlly(p3);
        b.addFoe(p4);
        b.addFoe(p5);
        b.addFoe(p6);
        b.go();
    }
}
