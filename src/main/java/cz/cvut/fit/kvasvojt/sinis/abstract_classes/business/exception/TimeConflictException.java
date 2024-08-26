package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception;

public class TimeConflictException extends RuntimeException {
    public TimeConflictException(String message) {
        super(message);
    }
}
