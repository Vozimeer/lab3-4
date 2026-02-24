package abstractclasses;

import exceptions.AgeException;
import java.util.Objects;

// всё общее для живых существ
public abstract class Creature {
    protected final String name;
    protected final int age;

    public Creature(String name, int age) {
        this.name = name;
        if (age < 0) {
            throw new AgeException("возраст " + age + "??");
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public abstract void doAction();

    // equals по имени и возрасту - два одинаковых существа считаем равными
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Creature creature = (Creature) o;
        return age == creature.age && Objects.equals(name, creature.name);
    }

    // если equals true, то и hashCode должен быть одинаковым
    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    @Override
    public String toString() {
        return name + " (" + age + " годиков)";
    }
}