package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.Date;

@Data
public class RoleAssignmentPostDto {



    private String createdComment;


    @NotBlank(message = "Role cannot be blank")
    private String role;


}
