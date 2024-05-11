package cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums;

import lombok.Getter;

@Getter
public enum MembershipTypeEnum {

    SPORTS_MEMBERSHIP("SPORTS MEMBERSHIP"),
    BASIC_MEMBERSHIP("BASIC MEMBERSHIP");

    private final String value;

    MembershipTypeEnum(String value) {
        this.value = value;
    }

}
