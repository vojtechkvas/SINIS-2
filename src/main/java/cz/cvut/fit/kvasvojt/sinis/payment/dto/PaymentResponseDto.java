package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "7777")
    private Long idPayment;

    @Schema(example = "1500")
    private Integer sum;

    @Schema(example = "note ")
    private String note;
}
