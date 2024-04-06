package cz.cvut.fit.kvasvojt.sinis.member.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class RoomAccommodationResponseDto extends RecordableDeleteEntityResponseDto {
    private Long idRoomAccommodation;
    private MemberResponseDto member;
    private RoomDto room;

}
