package classes;

import abstractclasses.Creature;
import java.util.Objects;

// человек
public class Person extends Creature {
    private final String job; // работа у человека

    public Person(String name, int age, String job) {
        super(name, age);
        this.job = job;
    }

    public String getJob() {
        return job;
    }

    @Override
    public void doAction() {
        System.out.println("  " + name + " тут работает: " + job);
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false; // сравниваем name и age из родителя
        Person person = (Person) o;
        return Objects.equals(job, person.job); // сравниваем работу
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), job);
    }

    @Override
    public String toString() {
        return super.toString() + ", работает " + job;
    }
}