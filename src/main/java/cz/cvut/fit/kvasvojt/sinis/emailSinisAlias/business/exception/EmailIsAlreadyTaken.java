package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.business.exception;

public class EmailIsAlreadyTaken extends RuntimeException {
    public EmailIsAlreadyTaken(String message) {
        super(message);
    }

    public EmailIsAlreadyTaken() {
        super("Email is already taken.");
    }

}
