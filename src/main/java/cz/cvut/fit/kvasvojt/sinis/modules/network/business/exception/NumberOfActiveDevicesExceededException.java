package cz.cvut.fit.kvasvojt.sinis.modules.network.business.exception;


public class NumberOfActiveDevicesExceededException extends RuntimeException {
    public NumberOfActiveDevicesExceededException(String message) {
        super(message);
    }

    public NumberOfActiveDevicesExceededException(String message, Throwable cause) {
        super(message, cause);
    }
}