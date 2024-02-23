package cz.cvut.fit.kvasvojt.sinis.election.domain.enums;

import lombok.Getter;

@Getter
public enum ValidVotersTypeEnum {


    SINCOOLKA_COUNCIL("SINCOOLKA_COUNCIL"),
    SINKULEHO_REPRESENTATIVE("SINKULEHO_REPRESENTATIVE"),
    DEJVICKA_REPRESENTATIVE("DEJVICKA_REPRESENTATIVE");


    private final String value;

    ValidVotersTypeEnum(String value) {
        this.value = value;
    }

}
