package cz.cvut.fit.kvasvojt.sinis.member.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.DormitoryEnum;
import lombok.Data;

@Data
public class RoomDto {

    private DormitoryEnum dormitory;
    private String roomNumber;

}
