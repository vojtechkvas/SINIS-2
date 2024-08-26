package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception;

public class EntityAlreadyCreatedException extends IllegalStateException {
    public EntityAlreadyCreatedException() {
        super("Cannot create already created entity.");
    }

}
