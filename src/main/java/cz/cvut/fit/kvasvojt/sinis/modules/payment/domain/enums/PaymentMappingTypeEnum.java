package cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums;

import lombok.Getter;

@Getter
public enum PaymentMappingTypeEnum {
    MEMBERSHIP("MEMBERSHIP"),
    PRINTER("PRINTER");

    private final String type;

    PaymentMappingTypeEnum(String type) {
        this.type = type;
    }
}

