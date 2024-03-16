package cz.cvut.fit.kvasvojt.sinis.printer.dto;

import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PrintCreateDto {


    @NotNull(message = "MemberId cannot be blank.")
    private Long idMember;

    @Positive(message = "Pages must be positive.")
    private int pages;

    @NotNull(message = "Coverage cyan cannot be blank.")
    private PrinterResourceEnum paperResource;


    @Positive(message = "Coverage cyan cannot be blank.")
    private double coverageCyan;
    @Positive(message = "Coverage magenta cannot be blank.")
    private double coverageMagenta;
    @Positive(message = "Coverage yellow cannot be blank.")
    private double coverageYellow;
    @Positive(message = "Coverage black cannot be blank.")
    private double coverageBlack;

    @NotNull(message = "Both sides cannot be blank.")
    private boolean isBothSides;

    @AssertTrue(message = "Paper resource must be a paper.")
    public boolean isPaperResourceValidPaper() {
        return paperResource == PrinterResourceEnum.A3 || paperResource == PrinterResourceEnum.A4;
    }

}

