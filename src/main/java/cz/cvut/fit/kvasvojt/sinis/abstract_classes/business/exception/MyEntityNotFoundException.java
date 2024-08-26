package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception;


import jakarta.persistence.EntityNotFoundException;

public class MyEntityNotFoundException extends EntityNotFoundException {
    public MyEntityNotFoundException(String message) {
        super(message);
    }
}
