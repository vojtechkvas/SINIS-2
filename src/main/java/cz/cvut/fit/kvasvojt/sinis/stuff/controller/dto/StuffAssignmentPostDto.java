package cz.cvut.fit.kvasvojt.sinis.stuff.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.stuff.domain.enums.StuffTypeEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class StuffAssignmentPostDto {

    private String createdComment;

    @NotNull(message = "Stuff cannot be blank")
    private StuffTypeEnum stuff;
}
