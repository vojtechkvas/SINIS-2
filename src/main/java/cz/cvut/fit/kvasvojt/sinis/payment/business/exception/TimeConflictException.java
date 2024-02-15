package cz.cvut.fit.kvasvojt.sinis.payment.business.exception;

public class TimeConflictException extends RuntimeException {
    public TimeConflictException(String message) {
        super(message);
    }
}
