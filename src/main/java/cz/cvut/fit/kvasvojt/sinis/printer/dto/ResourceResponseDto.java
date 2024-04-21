package cz.cvut.fit.kvasvojt.sinis.printer.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.enums.PrinterResourceEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class ResourceResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "2108")
    private Long idResource;

    @Schema(example = "CYAN")
    private PrinterResourceEnum type;

    @Schema(example = "1.0")
    private double price;

    @Schema(example = "2025-02-18T18:36:06")
    private LocalDateTime priceBegin;

    @Schema(example = "2026-04-15T18:36:06")
    private LocalDateTime priceEnd;

}
