package cz.cvut.fit.kvasvojt.sinis.modules.printer.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.MemberCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class TransactionCreateDto extends MemberCreateDto {

    @Schema(example = "1000000")
    @NotNull(message = "Credit cannot be blank.")
    private int credit;

    @Schema(example = "10000000")
    @NotNull(message = "Bonus credit cannot be blank.")
    private int bonusCredit;

}
