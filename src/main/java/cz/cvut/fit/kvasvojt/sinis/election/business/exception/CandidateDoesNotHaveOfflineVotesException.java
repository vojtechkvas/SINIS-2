package cz.cvut.fit.kvasvojt.sinis.election.business.exception;


public class CandidateDoesNotHaveOfflineVotesException extends RuntimeException {
    public CandidateDoesNotHaveOfflineVotesException(String message) {
        super(message);
    }

    public CandidateDoesNotHaveOfflineVotesException(String message, Throwable cause) {
        super(message, cause);
    }
}