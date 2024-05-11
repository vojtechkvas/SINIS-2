package cz.cvut.fit.kvasvojt.sinis.modules.stuff.dto;

import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.enums.StuffTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class StuffDto {

    @Schema(example = "CUP")
    private StuffTypeEnum type;

    @Schema(example = "Sincoolka plastic cup")
    private String description;

}
