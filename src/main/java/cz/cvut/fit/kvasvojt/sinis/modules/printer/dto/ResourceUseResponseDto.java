package cz.cvut.fit.kvasvojt.sinis.modules.printer.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ResourceUseResponseDto {

    @Schema(example = "0.01")
    private double amount;

    private ResourceResponseDto resource;
}
