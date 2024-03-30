package cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception;


public class FailToSaveOrInsertInDatabaseException extends RuntimeException {
    public FailToSaveOrInsertInDatabaseException(String message) {
        super(message);
    }
}
