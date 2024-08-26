package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentMembershipForgivenessResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "25")
    private Long idPaymentMembershipForgiveness;
    private MembershipWithoutPaymentMembershipForgivenessResponseDto membership;

}
