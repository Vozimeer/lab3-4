package classes;

import abstractclasses.Creature;

// Белоснежка - главная героиня, лежит в гробу
public class SnowWhite extends Creature {
    private boolean inCoffin;   // в гробу ли она сейчас
    private Coffin coffin;       // её гроб

    public SnowWhite(String name, int age, Coffin coffin) {
        super(name, age);
        this.coffin = coffin;
        this.inCoffin = true;    // по сюжету она в гробу
    }

    // что делает Белоснежка? лежит
    @Override
    public void doAction() {
        System.out.println("  " + name + " тихонечко лежит в гробу");
    }

    public boolean isInCoffin() {
        return inCoffin;
    }

    public Coffin getCoffin() {
        return coffin;
    }

    @Override
    public String toString() {
        return super.toString() + (inCoffin ? " [пока в гробу]" : "");
    }
}