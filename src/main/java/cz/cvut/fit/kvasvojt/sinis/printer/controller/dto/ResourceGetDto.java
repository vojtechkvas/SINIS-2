package cz.cvut.fit.kvasvojt.sinis.printer.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResourceGetDto extends CreatedDeletedGetDto {

    private PrinterResourceEnum type;
    private double price;
    private LocalDateTime priceBegin;
    private LocalDateTime priceEnd;
}
