package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.DormitoryEnum;
import lombok.Data;

@Data
public class RoomDto {

    private DormitoryEnum dormitory;
    private String roomNumber;

}
