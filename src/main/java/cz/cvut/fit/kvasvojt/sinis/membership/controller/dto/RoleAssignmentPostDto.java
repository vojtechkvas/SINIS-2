package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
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
