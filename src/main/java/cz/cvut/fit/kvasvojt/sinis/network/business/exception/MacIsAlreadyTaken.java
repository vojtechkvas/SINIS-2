package cz.cvut.fit.kvasvojt.sinis.network.business.exception;


public class MacIsAlreadyTaken extends RuntimeException {
    public MacIsAlreadyTaken(String message) {
        super(message);
    }

    public MacIsAlreadyTaken() {
        super("Mac is already taken.");
    }

}
