package cz.cvut.fit.kvasvojt.sinis.member.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedAndMemberCreateDto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class RoomAccommodationCreateDto extends CreatedAndMemberCreateDto {

    @Positive(message = "idRoom must be a positive integer.")
    @NotNull(message = "idRoom cannot be blank.")
    private Long idRoom;
}
