package cz.cvut.fit.kvasvojt.sinis.printer.business.exception;

public class PriceForPrinterResourceHasGap extends RuntimeException {
    public PriceForPrinterResourceHasGap(String message) {
        super(message);
    }

    public PriceForPrinterResourceHasGap() {
        super("Cannot delete resource because it will create gap.");
    }

}
