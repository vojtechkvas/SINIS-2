package cz.cvut.fit.kvasvojt.sinis.security;


public class SecurityConstants {
    public static final long JWT_EXPIRATION = 30 * 60 * 1000L;

    private SecurityConstants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}