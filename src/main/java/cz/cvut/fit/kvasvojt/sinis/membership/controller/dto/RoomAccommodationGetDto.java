package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import lombok.Data;

@Data
public class RoomAccommodationGetDto extends CreatedDeletedGetDto {

    private MemberGetDto member;
    private RoomDto room;

}
