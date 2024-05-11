package cz.cvut.fit.kvasvojt.sinis.modules.printer.business.exception;

public class PriceForPrinterResourceHasGapException extends RuntimeException {
    public PriceForPrinterResourceHasGapException(String message) {
        super(message);
    }

    public PriceForPrinterResourceHasGapException() {
        super("Cannot delete resource because it will create gap.");
    }

}
