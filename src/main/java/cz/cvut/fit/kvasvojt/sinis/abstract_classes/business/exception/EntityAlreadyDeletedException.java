package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception;

public class EntityAlreadyDeletedException extends IllegalStateException {
    public EntityAlreadyDeletedException() {
        super("The entity has already been deleted.");
    }

    public EntityAlreadyDeletedException(String message) {
        super(message);
    }
}
