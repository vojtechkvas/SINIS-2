package cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception;


import jakarta.persistence.EntityNotFoundException;

public class MyEntityNotFoundException extends EntityNotFoundException {
    public MyEntityNotFoundException(String message) {
        super(message);
    }
}
