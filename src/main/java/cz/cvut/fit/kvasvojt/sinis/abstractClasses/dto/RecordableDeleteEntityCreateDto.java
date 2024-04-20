package cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RecordableDeleteEntityCreateDto {

    @Schema(defaultValue = "Reason for deletion.")
    @NotBlank(message = "Delete comment cannot be blank.")
    @Size(max = 256, message = "Delete comment cannot exceed {max} characters.")
    private String deletedComment;
}
