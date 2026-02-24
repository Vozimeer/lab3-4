package enums;

// список птиц, которые есть в сказке
public enum BirdType {
    OWL("сова"),
    RAVEN("ворон"),
    DOVE("голубь");

    private final String russianName;

    BirdType(String russianName) {
        this.russianName = russianName;
    }

    public String getRussianName() {
        return russianName;
    }
}