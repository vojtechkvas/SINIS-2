package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception;


public class FailToSaveOrInsertInDatabaseException extends RuntimeException {
    public FailToSaveOrInsertInDatabaseException(String message) {
        super(message);
    }
}
