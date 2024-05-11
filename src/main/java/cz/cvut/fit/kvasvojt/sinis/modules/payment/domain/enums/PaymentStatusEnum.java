package cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums;

import lombok.Getter;

@Getter
public enum PaymentStatusEnum {


    PENDING("PENDING"),
    PAID("PAID"),
    CANCELLED("CANCELLED");


    private final String value;

    PaymentStatusEnum(String value) {
        this.value = value;
    }

}
