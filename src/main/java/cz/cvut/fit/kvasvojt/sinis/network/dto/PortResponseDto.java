package cz.cvut.fit.kvasvojt.sinis.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PortResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(defaultValue = "11")
    private Long idPort;
    @Schema(defaultValue = "rosa.name")
    private String name;
    private SocketResponseDto socket;
    private SwitchResponseDto switchEntity;

}
