package cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class MemberRecordCreateDto extends RecordableEntityCreateDto {

    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;
}
