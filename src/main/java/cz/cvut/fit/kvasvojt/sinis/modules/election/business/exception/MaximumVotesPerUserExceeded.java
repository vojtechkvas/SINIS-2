package cz.cvut.fit.kvasvojt.sinis.modules.election.business.exception;

public class MaximumVotesPerUserExceeded extends RuntimeException {
    public MaximumVotesPerUserExceeded(String message) {
        super(message);
    }
}
