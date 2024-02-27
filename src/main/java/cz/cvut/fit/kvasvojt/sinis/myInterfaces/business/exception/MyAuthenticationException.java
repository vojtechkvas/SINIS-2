package cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception;

import org.springframework.security.core.AuthenticationException;

public class MyAuthenticationException extends AuthenticationException {
    public MyAuthenticationException(String message) {
        super(message);
    }
}
