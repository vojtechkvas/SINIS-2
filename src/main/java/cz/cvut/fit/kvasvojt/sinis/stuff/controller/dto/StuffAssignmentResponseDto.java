package cz.cvut.fit.kvasvojt.sinis.stuff.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.MemberResponseDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class StuffAssignmentResponseDto extends CreatedDeletedResponseDto {
    private Long idStuffAssignment;
    private StuffDto stuff;
    private MemberResponseDto member;

}
