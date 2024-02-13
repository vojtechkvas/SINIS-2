package cz.cvut.fit.kvasvojt.sinis.membership.business.exception;

public class MemberAlreadyHasValidMembership extends RuntimeException {
    public MemberAlreadyHasValidMembership(String message) {
        super(message);
    }
    public MemberAlreadyHasValidMembership() {
        super("Cannot create membership because user already has valid membership.");
    }


}
