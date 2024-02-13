package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentPostDto extends CreatedPostDto {

    @NotNull(message = "Sum cannot be blank.")
    private Integer sum;

    @NotBlank(message = "Note cannot be blank.")
    private String note;

}
