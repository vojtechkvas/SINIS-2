package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentCreateDto extends RecordableEntityCreateDto {

    @Schema(example = "1500")
    @NotNull(message = "Sum cannot be blank.")
    private Integer sum;
}
