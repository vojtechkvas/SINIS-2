package cz.cvut.fit.kvasvojt.sinis.modules.printer.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityAndMemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class TransactionResponseDto extends RecordableDeleteEntityAndMemberResponseDto {

    @Schema(example = "1")
    private Long idTransaction;

    @Schema(example = "1000000")
    private int credit;

    @Schema(example = "10000000")
    private int bonusCredit;

}
