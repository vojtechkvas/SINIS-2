package cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CreatedAndMemberCreateDto extends CreatedCreateDto {

    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;
}
