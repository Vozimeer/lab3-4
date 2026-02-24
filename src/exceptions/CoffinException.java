package exceptions;

// checked исключение - про него компилятор будет напоминать
public class CoffinException extends Exception {

    public CoffinException(String message) {
        super(message);
    }

    @Override
    public String getMessage() {
        return "[Проблема с гробом] " + super.getMessage();
    }
}