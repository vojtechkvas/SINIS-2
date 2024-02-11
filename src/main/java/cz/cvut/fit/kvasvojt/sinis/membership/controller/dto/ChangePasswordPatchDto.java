package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ChangePasswordPatchDto {

    @NotBlank(message = "Old password cannot be blank.")
    private String oldPassword;

    @NotBlank(message = "New password cannot be blank.")
    private String newPassword;
}
