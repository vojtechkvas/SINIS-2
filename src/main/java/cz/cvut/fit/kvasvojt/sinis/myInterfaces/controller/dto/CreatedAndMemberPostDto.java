package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreatedAndMemberPostDto {

    @NotBlank(message = "Create comment cannot be blank.")
    private String createdComment;
}
