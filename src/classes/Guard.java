package classes;

import java.util.Objects;

// стражник - человек с оружием
public class Guard extends Person {
    private String weapon; // чем вооружен

    public Guard(String name, int age, String weapon) {
        super(name, age, "стражник");
        this.weapon = weapon;
    }

    public void guard() {
        System.out.println("  " + name + " стоит на страже с " + weapon);
    }

    public String getWeapon() {
        return weapon;
    }

    // переопределяем с учётом оружия
    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        Guard guard = (Guard) o;
        return Objects.equals(weapon, guard.weapon);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), weapon);
    }

    @Override
    public String toString() {
        return super.toString() + ", вооружен " + weapon;
    }
}