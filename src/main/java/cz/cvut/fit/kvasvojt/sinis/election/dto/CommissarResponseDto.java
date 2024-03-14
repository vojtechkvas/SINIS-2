package cz.cvut.fit.kvasvojt.sinis.election.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.CreatedDeletedAndMemberResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CommissarResponseDto extends CreatedDeletedAndMemberResponseDto {
    private Long idCommissar;
}
