package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RoleAssignmentPostDto {

    private String createdComment;

    @NotNull(message = "Role cannot be blank")
    private RoleTypeEnum role;
}
