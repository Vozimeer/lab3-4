package records;

// record сам генерирует конструктор, геттеры, equals, hashCode
public record Inscription(String text, String language) {

    @Override
    public String toString() {
        return "\"" + text + "\" (" + language + ")";
    }
}