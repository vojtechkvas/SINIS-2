package cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception;

public class EntityAlreadyAssignedException extends RuntimeException {
    public EntityAlreadyAssignedException(String message) {
        super(message);
    }

}
