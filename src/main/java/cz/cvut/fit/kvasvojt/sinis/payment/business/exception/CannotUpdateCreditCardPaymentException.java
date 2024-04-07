package cz.cvut.fit.kvasvojt.sinis.payment.business.exception;

public class CannotUpdateCreditCardPaymentException extends RuntimeException {

    public CannotUpdateCreditCardPaymentException(String message) {
        super(message);
    }

}
