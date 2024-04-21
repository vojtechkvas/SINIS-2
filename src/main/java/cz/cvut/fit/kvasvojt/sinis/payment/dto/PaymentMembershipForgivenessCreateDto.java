package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentMembershipForgivenessCreateDto extends RecordableEntityCreateDto {

    @Schema(example = "{{idMember}}")
    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;

    @Schema(example = "{{idSemester}}")
    @NotNull(message = "idSemester cannot be blank.")
    private Long idSemester;

    @Schema(example = "SPORTS_MEMBERSHIP")
    @NotNull(message = "membershipType cannot be blank.")
    private MembershipTypeEnum membershipType;

}
