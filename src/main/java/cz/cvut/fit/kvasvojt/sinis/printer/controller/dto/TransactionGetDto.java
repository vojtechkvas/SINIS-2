package cz.cvut.fit.kvasvojt.sinis.printer.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedAndMemberGetDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class TransactionGetDto extends CreatedDeletedAndMemberGetDto {

    private Long idTransaction;
    private int credit;
    private int bonusCredit;

}
