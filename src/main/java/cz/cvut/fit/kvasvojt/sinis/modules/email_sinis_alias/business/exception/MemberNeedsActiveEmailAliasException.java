package cz.cvut.fit.kvasvojt.sinis.modules.email_sinis_alias.business.exception;


public class MemberNeedsActiveEmailAliasException extends RuntimeException {
    public MemberNeedsActiveEmailAliasException(String message) {
        super(message);
    }

    public MemberNeedsActiveEmailAliasException(String message, Throwable cause) {
        super(message, cause);
    }
}