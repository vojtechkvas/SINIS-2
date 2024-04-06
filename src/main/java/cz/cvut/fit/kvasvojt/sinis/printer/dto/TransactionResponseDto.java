package cz.cvut.fit.kvasvojt.sinis.printer.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityAndMemberResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class TransactionResponseDto extends RecordableDeleteEntityAndMemberResponseDto {

    private Long idTransaction;
    private int credit;
    private int bonusCredit;

}
