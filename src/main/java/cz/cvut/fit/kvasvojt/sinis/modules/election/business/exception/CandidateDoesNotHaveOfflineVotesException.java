package cz.cvut.fit.kvasvojt.sinis.modules.election.business.exception;


public class CandidateDoesNotHaveOfflineVotesException extends RuntimeException {
    public CandidateDoesNotHaveOfflineVotesException(String message) {
        super(message);
    }

    public CandidateDoesNotHaveOfflineVotesException(String message, Throwable cause) {
        super(message, cause);
    }
}