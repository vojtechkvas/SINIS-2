package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.business.exception;


public class MemberNeedsActiveEmailAliasException extends RuntimeException {
    public MemberNeedsActiveEmailAliasException(String message) {
        super(message);
    }

    public MemberNeedsActiveEmailAliasException(String message, Throwable cause) {
        super(message, cause);
    }
}