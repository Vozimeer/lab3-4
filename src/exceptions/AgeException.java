package exceptions;

// unchecked исключение - можно не обрабатывать и компиляция произойдет
public class AgeException extends RuntimeException {

    public AgeException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return "[Возраст каким-то странным оказался] " + super.getMessage();
    }
}