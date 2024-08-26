package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableEntityCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class PaymentCreateDto extends RecordableEntityCreateDto {

    @Schema(example = "1500")
    @NotNull(message = "Sum cannot be blank.")
    private Integer sum;
}
