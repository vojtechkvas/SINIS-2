package cz.cvut.fit.kvasvojt.sinis.modules.payment.business.exception;

public class CannotUpdateCreditCardPaymentException extends RuntimeException {

    public CannotUpdateCreditCardPaymentException(String message) {
        super(message);
    }

}
