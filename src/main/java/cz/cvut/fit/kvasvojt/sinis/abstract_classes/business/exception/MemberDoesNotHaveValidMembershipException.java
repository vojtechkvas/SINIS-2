package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception;

public class MemberDoesNotHaveValidMembershipException extends RuntimeException {
    public MemberDoesNotHaveValidMembershipException(String message) {
        super(message);
    }
}
