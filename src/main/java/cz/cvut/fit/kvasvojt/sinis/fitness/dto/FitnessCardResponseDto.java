package cz.cvut.fit.kvasvojt.sinis.fitness.dto;

import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberResponseDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.CreatedDeletedResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class FitnessCardResponseDto extends CreatedDeletedResponseDto {

    private Long idFitnessCard;
    private String cardPrint;
    private MemberResponseDto member;

}
