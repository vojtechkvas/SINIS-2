package cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RecordableDeleteEntityCreateDto {

    @NotBlank(message = "Delete comment cannot be blank.")
    @Size(max = 256, message = "Delete comment cannot exceed {max} characters.")
    private String deletedComment;
}
