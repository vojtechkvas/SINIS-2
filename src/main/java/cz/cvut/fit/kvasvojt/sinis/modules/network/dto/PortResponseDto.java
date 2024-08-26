package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PortResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "11")
    private Long idPort;
    @Schema(example = "rosa.name")
    private String name;
    private SocketResponseDto socket;
    private SwitchResponseDto switchEntity;

}
