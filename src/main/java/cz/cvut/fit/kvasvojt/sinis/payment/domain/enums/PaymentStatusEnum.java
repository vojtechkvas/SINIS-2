package cz.cvut.fit.kvasvojt.sinis.payment.domain.enums;

import lombok.Getter;

@Getter
public enum PaymentStatusEnum {


    PENDING("PENDING"),
    //  OK("OK"),
    //  ERROR("ERROR"),
    PAID("PAID"),
    //  AUTHORIZED("AUTHORIZED"),
    CANCELLED("CANCELLED");


    private final String value;

    PaymentStatusEnum(String value) {
        this.value = value;
    }

}
