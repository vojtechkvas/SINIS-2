package cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RecordableDeleteEntityCreateDto {

    @NotBlank(message = "Delete comment cannot be blank.")
    private String deletedComment;
}
