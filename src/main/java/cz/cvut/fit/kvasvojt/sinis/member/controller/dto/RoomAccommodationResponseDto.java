package cz.cvut.fit.kvasvojt.sinis.member.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class RoomAccommodationResponseDto extends CreatedDeletedResponseDto {
    private Long idRoomAccommodation;
    private MemberResponseDto member;
    private RoomDto room;

}
