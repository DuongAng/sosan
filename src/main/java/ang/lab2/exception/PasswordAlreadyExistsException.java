package ang.lab2.exception;

public class PasswordAlreadyExistsException extends AlreadyExistsException {
    public PasswordAlreadyExistsException() {
        super();
    }

    public PasswordAlreadyExistsException(String msg) {
        super(msg);
    }
}