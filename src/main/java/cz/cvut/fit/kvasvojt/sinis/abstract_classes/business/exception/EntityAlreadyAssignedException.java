package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception;

public class EntityAlreadyAssignedException extends RuntimeException {
    public EntityAlreadyAssignedException(String message) {
        super(message);
    }

}
