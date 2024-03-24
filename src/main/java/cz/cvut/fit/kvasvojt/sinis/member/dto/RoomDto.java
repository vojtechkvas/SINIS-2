package cz.cvut.fit.kvasvojt.sinis.member.dto;

import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.DormitoryEnum;
import lombok.Data;

@Data
public class RoomDto {

    private Long idRoom;
    private DormitoryEnum dormitory;
    private String roomNumber;

}
