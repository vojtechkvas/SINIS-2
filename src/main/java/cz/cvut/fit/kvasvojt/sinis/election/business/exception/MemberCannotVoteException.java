package cz.cvut.fit.kvasvojt.sinis.election.business.exception;

public class MemberCannotVoteException extends RuntimeException {
    public MemberCannotVoteException(String message) {
        super(message);
    }
}
