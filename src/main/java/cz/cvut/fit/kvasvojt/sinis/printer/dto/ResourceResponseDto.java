package cz.cvut.fit.kvasvojt.sinis.printer.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class ResourceResponseDto extends RecordableDeleteEntityResponseDto {

    private Long idResource;
    private PrinterResourceEnum type;
    private double price;
    private LocalDateTime priceBegin;
    private LocalDateTime priceEnd;
}
