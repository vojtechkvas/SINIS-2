package cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class FitnessCardGetDto extends CreatedDeletedGetDto {

    private Long idFitnessCard;
    private String cardPrint;
    private MemberGetDto member;

}
