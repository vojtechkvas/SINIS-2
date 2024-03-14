package cz.cvut.fit.kvasvojt.sinis.printer.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedCreateDto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class TransactionCreateDto extends CreatedCreateDto {

    @NotNull(message = "Credit cannot be blank.")
    private int credit;

    @NotNull(message = "Bonus credit cannot be blank.")
    private int bonusCredit;

}
