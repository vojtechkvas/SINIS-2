package cz.cvut.fit.kvasvojt.sinis.printer.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TransactionGetDto extends CreatedDeletedGetDto {

    @NotNull(message = "Credit cannot be blank.")
    private int credit;

    @NotNull(message = "Bonus credit cannot be blank.")
    private int bonusCredit;

}
