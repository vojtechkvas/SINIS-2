package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedCreateDto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentCreateDto extends CreatedCreateDto {

    @NotNull(message = "Sum cannot be blank.")
    private Integer sum;


}
