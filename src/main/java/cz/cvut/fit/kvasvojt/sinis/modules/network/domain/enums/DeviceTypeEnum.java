package cz.cvut.fit.kvasvojt.sinis.modules.network.domain.enums;

import lombok.Getter;

@Getter
public enum DeviceTypeEnum {

    NOTEBOOK("NOTEBOOK"),
    TABLET("NOTEBOOK"),
    DESKTOP("DESKTOP"),
    MOBILE_IPHONE("MOBILE_IPHONE"),
    MOBILE_ANDROID("MOBILE_ANDROID");

    private final String value;

    DeviceTypeEnum(String value) {
        this.value = value;
    }

}
