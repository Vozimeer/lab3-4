import classes.*;
import enums.BirdType;
import exceptions.*;
import records.Inscription;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        // random чтоб охранник менялся
        Random rand = new Random();

        // надпись на гробу
        Inscription inscription = new Inscription("Здесь лежит королевская дочь Белоснежка", "русский");
        System.out.println("Надпись: " + inscription);

        // гроб
        Coffin coffin = new Coffin("стеклянный", inscription);
        System.out.println("Гроб: " + coffin);

        // Белоснежка
        SnowWhite snowWhite = new SnowWhite("Белоснежка", 16, coffin);
        System.out.println("Персонаж: " + snowWhite);

        // стражники в ArrayList
        ArrayList<Guard> guards = new ArrayList<>();
        guards.add(new Guard("Саша", 18, "меч"));
        guards.add(new Guard("Даня", 17, "копье"));
        guards.add(new Guard("Денис", 18, "лук"));

        System.out.println("\nСтражники (" + guards.size() + " шт.):");
        for (Guard g : guards) {
            System.out.println("  - " + g);
        }

        // птицы (тоже ArrayList)
        ArrayList<Bird> birds = new ArrayList<>();
        birds.add(new Bird("Ушастик", 2, BirdType.OWL));
        birds.add(new Bird("Черныш", 4, BirdType.RAVEN));
        birds.add(new Bird("Белый", 1, BirdType.DOVE));

        System.out.println("\nПтицы:");
        for (Bird b : birds) {
            System.out.println("  - " + b);
        }

        System.out.println("\n=== НАЧАЛОСЬ ===\n");

        // несут гроб
        System.out.println("Стражники потащили гроб на гору:");
        for (Guard g : guards) {
            System.out.println("  " + g.getName() + " тащит");
        }

        // поставили и оставили одного
        System.out.println("\nПоставили гроб на вершине");
        // рандомно выбираем, кто останется
        int randomGuard = rand.nextInt(guards.size());
        Guard mainGuard = guards.get(randomGuard);
        System.out.println("  Остался караулить: " + mainGuard.getName());
        mainGuard.guard();

        // птицы оплакивают
        System.out.println("\nПтицы прилетели поплакать:");
        for (Bird b : birds) {
            b.doAction();
        }

        // открываем гроб (с обработкой исключения, иначе даже не скомпилируется)
        System.out.println("\nПробуем открыть гроб:");
        try {
            System.out.println("  Разок:");
            coffin.open();

            System.out.println("  Ещё разок (будет ошибка):");
            coffin.open();
        } catch (CoffinException e) {
            System.out.println("  ! " + e.getMessage());
        }

        // проверка возраста (runtimeException можно не ловить)
        System.out.println("\nПробуем создать персонажа с отрицательным возрастом:");
        try {
            Person badPerson = new Person("Тест", -5, "тест");
        } catch (AgeException e) {
            System.out.println("  ! " + e.getMessage());
        }

        // демонстрация equals и hashCode
        System.out.println("\n=== ПРОВЕРКА equals И hashCode ===");
        Guard g1 = new Guard("Тестовый", 20, "меч");
        Guard g2 = new Guard("Тестовый", 20, "меч");
        Guard g3 = new Guard("Другой", 30, "лук");

        System.out.println("g1.equals(g2): " + g1.equals(g2) + " (должно быть true - одинаковые)");
        System.out.println("g1.equals(g3): " + g1.equals(g3) + " (должно быть false - разные)");
        System.out.println("hashCode g1: " + g1.hashCode());
        System.out.println("hashCode g2: " + g2.hashCode() + " (такой же, как у g1)");
        System.out.println("hashCode g3: " + g3.hashCode() + " (отличается)");

        // демонстрация toString
        System.out.println("\n=== toString ДЛЯ РАЗНЫХ ОБЪЕКТОВ ===");
        System.out.println("  Стражник: " + g1);
        System.out.println("  Птица: " + birds.get(0));
        System.out.println("  Гроб: " + coffin);
    }
}