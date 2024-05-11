package cz.cvut.fit.kvasvojt.sinis.modules.election.business.exception;

public class MemberCannotVoteException extends RuntimeException {
    public MemberCannotVoteException(String message) {
        super(message);
    }
}
