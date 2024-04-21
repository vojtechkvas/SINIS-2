package cz.cvut.fit.kvasvojt.sinis.printer.dto;

import cz.cvut.fit.kvasvojt.sinis.printer.domain.Resource;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ResourceUseResponseDto {

    @Schema(example = "0.01")
    private double amount;

    private Resource resource;
}
