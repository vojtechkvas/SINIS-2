package cz.cvut.fit.kvasvojt.sinis.printer.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedAndMemberCreateDto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class TransactionCreateDto extends CreatedAndMemberCreateDto {

    @NotNull(message = "Credit cannot be blank.")
    private int credit;

    @NotNull(message = "Bonus credit cannot be blank.")
    private int bonusCredit;

}
