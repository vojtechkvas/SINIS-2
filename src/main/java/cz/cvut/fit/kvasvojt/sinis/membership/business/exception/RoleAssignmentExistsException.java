package cz.cvut.fit.kvasvojt.sinis.membership.business.exception;

public class RoleAssignmentExistsException extends RuntimeException {

    public RoleAssignmentExistsException() {
        super("Member already owns this role.");
    }

    public RoleAssignmentExistsException(String message) {
        super(message);
    }

    public RoleAssignmentExistsException(String message, Throwable cause) {
        super(message, cause);
    }
}
