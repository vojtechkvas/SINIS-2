package cz.cvut.fit.kvasvojt.sinis.printer.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class ResourceCreateDto extends CreatedCreateDto {


    @NotNull(message = "Printer Resource cannot be blank.")
    private PrinterResourceEnum type;

    @Positive(message = "Price cannot be negative.")
    private double price;

    @NotNull(message = "Price begin cannot be blank.")
    private LocalDateTime priceBegin;

    @NotNull(message = "Price end cannot be blank.")
    private LocalDateTime priceEnd;

    @AssertTrue(message = "Start of price must be before end of price.")
    public boolean isStartOfPriceBeforeEndOfPrice() {
        return priceBegin.isBefore(priceEnd);
    }

    /*
    @AssertTrue(message = "Price begin must be in the future.")
    public boolean isPriceBeginInFuture() {
       return priceBegin.isAfter(LocalDateTime.now());
    }
*/
        }
