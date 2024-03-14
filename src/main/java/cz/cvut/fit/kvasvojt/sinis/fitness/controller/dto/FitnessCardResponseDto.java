package cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.MemberResponseDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class FitnessCardResponseDto extends CreatedDeletedResponseDto {

    private Long idFitnessCard;
    private String cardPrint;
    private MemberResponseDto member;

}
