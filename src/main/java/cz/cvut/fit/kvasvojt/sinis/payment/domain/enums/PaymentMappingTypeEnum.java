package cz.cvut.fit.kvasvojt.sinis.payment.domain.enums;

import lombok.Getter;

@Getter
public enum BankTransferTypeEnum {
    MEMBERSHIP("MEMBERSHIP"),
    PRINTER("PRINTER");

    private final String type;

    BankTransferTypeEnum(String type) {
        this.type = type;
    }
}

