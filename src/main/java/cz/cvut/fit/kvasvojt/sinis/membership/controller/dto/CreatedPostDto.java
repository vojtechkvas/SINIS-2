package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreatedPostDto {

    @NotBlank(message = "Create comment cannot be blank.")
    private String createdComment;
}
