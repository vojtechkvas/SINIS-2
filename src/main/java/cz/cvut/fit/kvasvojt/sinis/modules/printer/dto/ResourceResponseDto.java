package cz.cvut.fit.kvasvojt.sinis.modules.printer.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.enums.PrinterResourceEnum;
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

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2225-08-31T23:59:59")
    private LocalDateTime priceBegin;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2226-08-31T23:59:59")
    private LocalDateTime priceEnd;

}
