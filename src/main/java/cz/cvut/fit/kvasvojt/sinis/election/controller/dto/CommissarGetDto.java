package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedAndMemberGetDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CommissarGetDto extends CreatedDeletedAndMemberGetDto {
    private Long idCommissar;
}
