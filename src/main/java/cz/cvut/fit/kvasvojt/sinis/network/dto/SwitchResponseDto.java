package cz.cvut.fit.kvasvojt.sinis.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class SwitchResponseDto extends RecordableDeleteEntityResponseDto {


    @Schema(defaultValue = "10")
    private Long idSwitch;

    @Schema(defaultValue = "tiffany.name")
    private String name;
}
