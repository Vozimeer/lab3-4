package classes;

import exceptions.CoffinException;
import records.Inscription;
import java.util.Objects;

// гроб
public class Coffin {
    private final String material;      // из чего сделан
    private final Inscription inscription; // что написано

    private boolean isOpen;       // открыт или нет

    public Coffin(String material, Inscription inscription) {
        this.material = material;
        this.inscription = inscription;
        this.isOpen = false;      // новый гроб всегда закрыт
    }

    public void open() throws CoffinException {
        if (isOpen) {
            // если уже открыт ругаемся исключением
            throw new CoffinException("да он же уже открыт.");
        }
        isOpen = true;
        System.out.println("  Гроб открыли. Теперь " + material + " гроб видно со всех сторон.");
    }

    public boolean isOpen() {
        return isOpen;
    }

    public String getMaterial() {
        return material;
    }

    public Inscription getInscription() {
        return inscription;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coffin coffin = (Coffin) o;
        return isOpen == coffin.isOpen &&
                Objects.equals(material, coffin.material) &&
                Objects.equals(inscription, coffin.inscription);
    }

    @Override
    public int hashCode() {
        return Objects.hash(material, inscription, isOpen);
    }

    @Override
    public String toString() {
        return material + " гроб" + (isOpen ? " (открыт)" : " (закрыт)") +
                ", на нем написано: \"" + inscription.text() + "\"";
    }
}