package cz.cvut.fit.kvasvojt.sinis.member.dto;

import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.DormitoryEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class RoomResponseDto {

    @Schema(defaultValue = "99")
    private Long idRoom;

    @Schema(defaultValue = "DEJVICKA")
    private DormitoryEnum dormitory;

    @Schema(defaultValue = "99")
    private String roomNumber;

}
