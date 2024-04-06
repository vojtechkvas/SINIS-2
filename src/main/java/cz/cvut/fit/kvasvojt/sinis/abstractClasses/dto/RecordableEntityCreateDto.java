package cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RecordableEntityCreateDto {

    @NotBlank(message = "Create comment cannot be blank.")
    private String createdComment;
}
