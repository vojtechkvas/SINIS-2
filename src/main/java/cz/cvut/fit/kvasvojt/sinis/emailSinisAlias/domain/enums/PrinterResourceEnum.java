package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.domain.enums;

import lombok.Getter;

@Getter
public enum PrinterResourceEnum {


    A4("A4"),
    A3("A3"),
    BLACK("BLACK"),
    CYAN("CYAN"),
    MAGENTA("MAGENTA"),
    YELLOW("YELLOW");


    private final String value;

    PrinterResourceEnum(String value) {
        this.value = value;
    }

}
