package cz.cvut.fit.kvasvojt.sinis.stuff.business.exception;

public class NumberOfStuffAssigmentExceededMaximum extends IllegalStateException {

    public NumberOfStuffAssigmentExceededMaximum() {
        super("Number of stuff assigment exceeded maximum.");
    }

    public NumberOfStuffAssigmentExceededMaximum(String message) {
        super(message);
    }

    public NumberOfStuffAssigmentExceededMaximum(String message, Throwable cause) {
        super(message, cause);
    }
}
