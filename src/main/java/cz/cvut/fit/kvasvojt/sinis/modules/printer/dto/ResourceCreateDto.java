package cz.cvut.fit.kvasvojt.sinis.modules.printer.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.enums.PrinterResourceEnum;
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

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2030-08-31T23:59:59")
    @NotNull(message = "Price begin cannot be blank.")
    private LocalDateTime priceBegin;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2031-08-31T23:59:59")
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
