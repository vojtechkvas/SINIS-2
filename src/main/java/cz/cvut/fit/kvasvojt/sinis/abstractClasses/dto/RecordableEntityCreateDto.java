package cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RecordableEntityCreateDto {

    @NotBlank(message = "Create comment cannot be blank.")
    @Size(max = 256, message = "Create comment cannot exceed {max} characters.")
    private String createdComment;
}
