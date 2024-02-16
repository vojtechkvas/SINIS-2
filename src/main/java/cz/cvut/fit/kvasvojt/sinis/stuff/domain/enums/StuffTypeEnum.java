package cz.cvut.fit.kvasvojt.sinis.stuff.domain.enums;


import lombok.Getter;

@Getter
public enum StuffTypeEnum {

    CUP("CUP");

    private final String value;

    StuffTypeEnum(String value) {
        this.value = value;
    }

}
