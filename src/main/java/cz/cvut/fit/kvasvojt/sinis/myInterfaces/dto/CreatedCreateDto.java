package cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreatedCreateDto {

    @NotBlank(message = "Create comment cannot be blank.")
    private String createdComment;
}
