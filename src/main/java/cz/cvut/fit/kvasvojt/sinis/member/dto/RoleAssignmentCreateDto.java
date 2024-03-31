package cz.cvut.fit.kvasvojt.sinis.member.dto;


import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedAndMemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class RoleAssignmentCreateDto extends CreatedAndMemberCreateDto {

    @NotNull(message = "Role cannot be blank")
    private RoleTypeEnum role;
}
