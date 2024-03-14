package cz.cvut.fit.kvasvojt.sinis.printer.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedResponseDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class ResourceResponseDto extends CreatedDeletedResponseDto {

    private Long idResource;
    private PrinterResourceEnum type;
    private double price;
    private LocalDateTime priceBegin;
    private LocalDateTime priceEnd;
}
