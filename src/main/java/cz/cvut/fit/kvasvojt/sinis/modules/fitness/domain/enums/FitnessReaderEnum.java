package cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.enums;


import lombok.Getter;

@Getter
public enum FitnessReaderEnum {

    GYM("GYM");

    private final String value;

    FitnessReaderEnum(String value) {
        this.value = value;
    }

}
