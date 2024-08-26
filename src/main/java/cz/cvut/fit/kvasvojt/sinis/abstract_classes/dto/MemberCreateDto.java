package cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class MemberCreateDto extends RecordableEntityCreateDto {

    @Schema(example = "7227")
    @Positive(message = "idMember must be a positive integer.")
    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;
}
