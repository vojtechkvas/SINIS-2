package cz.cvut.fit.kvasvojt.sinis.network.business.exception;


public class NumberOfActiveDevicesExceededException extends RuntimeException {
    public NumberOfActiveDevicesExceededException(String message) {
        super(message);
    }

    public NumberOfActiveDevicesExceededException(String message, Throwable cause) {
        super(message, cause);
    }
}