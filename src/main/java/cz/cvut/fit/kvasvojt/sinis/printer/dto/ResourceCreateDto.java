package cz.cvut.fit.kvasvojt.sinis.printer.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class ResourceCreateDto extends RecordableEntityCreateDto {


    @Schema(example = "CYAN")
    @NotNull(message = "Printer Resource cannot be blank.")
    private PrinterResourceEnum type;

    @Schema(example = "1")
    @Positive(message = "Price cannot be negative.")
    private double price;

    @Schema(example = "2022-02-18T18:36:06")
    @NotNull(message = "Price begin cannot be blank.")
    private LocalDateTime priceBegin;

    @Schema(example = "2026-04-15T18:36:06")
    @NotNull(message = "Price end cannot be blank.")
    private LocalDateTime priceEnd;

    @Schema(hidden = true)
    @AssertTrue(message = "Start of price must be before end of price.")
    public boolean isStartOfPriceBeforeEndOfPrice() {
        return priceBegin.isBefore(priceEnd);
    }

    @Schema(hidden = true)
    @AssertTrue(message = "Price begin must be in the future.")
    public boolean isPriceBeginInFuture() {
        return priceBegin.isAfter(LocalDateTime.now());
    }

}
