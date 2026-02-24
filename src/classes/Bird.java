package classes;

import abstractclasses.Creature;
import enums.BirdType;
import interfaces.Mourner;
import java.util.Objects;

// птица - умеет плакать (реализует Mourner)
public class Bird extends Creature implements Mourner {
    private final BirdType type; // сова, ворон или голубь

    public Bird(String name, int age, BirdType type) {
        super(name, age);
        this.type = type;
    }

    // реализация метода из интерфейса
    @Override
    public void mourn() {
        System.out.println("  " + type.getRussianName() + " " + name + " плачет: у-у-у, бедная Белоснежка!");
    }

    // действие птицы - плакать
    @Override
    public void doAction() {
        mourn();
    }

    public BirdType getType() {
        return type;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Bird bird = (Bird) o;
        return type == bird.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), type);
    }

    @Override
    public String toString() {
        return type.getRussianName() + " по имени " + name;
    }
}