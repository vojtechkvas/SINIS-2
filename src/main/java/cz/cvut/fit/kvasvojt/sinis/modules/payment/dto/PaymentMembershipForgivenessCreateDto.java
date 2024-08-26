package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentMembershipForgivenessCreateDto extends RecordableEntityCreateDto {

    @Schema(example = "1")
    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;

    @Schema(example = "1")
    @NotNull(message = "idSemester cannot be blank.")
    private Long idSemester;

    @Schema(example = "SPORTS_MEMBERSHIP")
    @NotNull(message = "membershipType cannot be blank.")
    private MembershipTypeEnum membershipType;

}
