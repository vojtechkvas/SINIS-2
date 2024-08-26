package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.RoomResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class SocketResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "58")
    private Long idSocket;

    @Schema(example = "johnpaul.name")
    private String name;

    private RoomResponseDto room;
}
