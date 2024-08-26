package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentMappingResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "524")
    private Long idPaymentMapping;

    private PaymentResponseDto payment;

    @Schema(example = "true")
    private boolean automatic;

    private List<MembershipResponseDto> memberships;
}
