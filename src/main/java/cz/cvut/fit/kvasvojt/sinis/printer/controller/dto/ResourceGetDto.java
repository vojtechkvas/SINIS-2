package cz.cvut.fit.kvasvojt.sinis.printer.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class ResourceGetDto extends CreatedDeletedGetDto {

    private Long idResource;
    private PrinterResourceEnum type;
    private double price;
    private LocalDateTime priceBegin;
    private LocalDateTime priceEnd;
}
