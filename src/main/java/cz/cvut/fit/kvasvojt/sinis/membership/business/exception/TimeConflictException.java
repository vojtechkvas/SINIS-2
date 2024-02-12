package cz.cvut.fit.kvasvojt.sinis.membership.business.exception;

public class TimeConflictException extends RuntimeException {
    public TimeConflictException(String message) {
        super(message);
    }
}
