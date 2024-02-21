package cz.cvut.fit.kvasvojt.sinis.stuff.business.exception;

public class NumberOfStuffAssigmentExceededMaximumException extends IllegalStateException {

    public NumberOfStuffAssigmentExceededMaximumException() {
        super("Number of stuff assigment for 1 member exceeded maximum.");
    }

}
