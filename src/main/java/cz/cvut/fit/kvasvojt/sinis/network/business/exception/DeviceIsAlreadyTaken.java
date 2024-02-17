package cz.cvut.fit.kvasvojt.sinis.network.business.exception;


public class DeviceIsAlreadyTaken extends RuntimeException {
    public DeviceIsAlreadyTaken(String message) {
        super(message);
    }

    public DeviceIsAlreadyTaken() {
        super("Device is already taken.");
    }

}
