package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class SwitchResponseDto extends RecordableDeleteEntityResponseDto {


    @Schema(example = "10")
    private Long idSwitch;

    @Schema(example = "tiffany.name")
    private String name;
}
