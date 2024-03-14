package cz.cvut.fit.kvasvojt.sinis.member.dto;


import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.CreatedCreateDto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class RoleAssignmentCreateDto  extends CreatedCreateDto {



    @NotNull(message = "Role cannot be blank")
    private RoleTypeEnum role;
}
