package cz.cvut.fit.kvasvojt.sinis.modules.election.domain.enums;

import lombok.Getter;

@Getter
public enum ElectionTypeEnum {


    SINCOOLKA_COUNCIL("SINCOOLKA_COUNCIL"),
    SINKULEHO_REPRESENTATIVE("SINKULEHO_REPRESENTATIVE"),
    DEJVICKA_REPRESENTATIVE("DEJVICKA_REPRESENTATIVE");


    private final String value;

    ElectionTypeEnum(String value) {
        this.value = value;
    }

}
