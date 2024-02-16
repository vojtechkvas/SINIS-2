package cz.cvut.fit.kvasvojt.sinis.fitness.business.exception;

public class FitnessCardIsAlreadyTaken extends RuntimeException {
    public FitnessCardIsAlreadyTaken(String message) {
        super(message);
    }

    public FitnessCardIsAlreadyTaken() {
        super("Card already exist.");
    }

}
