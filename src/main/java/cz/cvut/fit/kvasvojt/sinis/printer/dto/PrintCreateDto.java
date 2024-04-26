package cz.cvut.fit.kvasvojt.sinis.printer.dto;

import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PrintCreateDto {

    @Schema(example = "{{idMember}}")
    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;

    @Schema(example = "3")
    @Positive(message = "Pages must be positive.")
    private int pages;

    @Schema(example = "A4")
    @NotNull(message = "Coverage cyan cannot be blank.")
    private PrinterResourceEnum paperResource;

    @Schema(example = "0.1")
    @Positive(message = "Coverage cyan cannot be blank.")
    private double coverageCyan;

    @Schema(example = "0.0001")
    @Positive(message = "Coverage magenta cannot be blank.")
    private double coverageMagenta;

    @Schema(example = "0.0001")
    @Positive(message = "Coverage yellow cannot be blank.")
    private double coverageYellow;

    @Schema(example = "0.0001")
    @Positive(message = "Coverage black cannot be blank.")
    private double coverageBlack;

    @Schema(example = "true")
    @NotNull(message = "Both sides cannot be blank.")
    private boolean isBothSides;

    @Schema(hidden = true)
    @AssertTrue(message = "Paper resource must be a paper.")
    public boolean isPaperResourceValidPaper() {
        return paperResource == PrinterResourceEnum.A3 || paperResource == PrinterResourceEnum.A4;
    }

}

