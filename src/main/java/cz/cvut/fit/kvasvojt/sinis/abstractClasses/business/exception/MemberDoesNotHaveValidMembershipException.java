package cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception;

public class MemberDoesNotHaveValidMembershipException extends RuntimeException {
    public MemberDoesNotHaveValidMembershipException(String message) {
        super(message);
    }
}
