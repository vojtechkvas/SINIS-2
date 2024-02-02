package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;


import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;

@Data
public class RoleAssignmentPostDto {

    private String createdComment;

    @NotNull(message = "Role cannot be blank")
    private String role;
}
