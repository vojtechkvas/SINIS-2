package cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception;


public class FailToSaveOrInsertInDatabaseException extends RuntimeException {
    public FailToSaveOrInsertInDatabaseException(String message) {
        super(message);
    }
}
