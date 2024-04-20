package cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class MemberCreateDto extends RecordableEntityCreateDto {

    @Schema(defaultValue = "7227")
    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;
}
