package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

@Data
public class RoleAssignmentPostDto {

    private String createdComment;

    @NotNull(message = "Role cannot be blank")
    private RoleTypeEnum role;
}
