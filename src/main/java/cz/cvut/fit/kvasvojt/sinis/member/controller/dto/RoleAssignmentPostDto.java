package cz.cvut.fit.kvasvojt.sinis.member.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class RoleAssignmentPostDto  extends CreatedPostDto {



    @NotNull(message = "Role cannot be blank")
    private RoleTypeEnum role;
}
