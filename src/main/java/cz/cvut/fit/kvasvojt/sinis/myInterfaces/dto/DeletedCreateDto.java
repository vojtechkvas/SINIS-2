package cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class DeletedCreateDto {

    @NotBlank(message = "Delete comment cannot be blank.")
    private String deletedComment;
}
