package cz.cvut.fit.kvasvojt.sinis.stuff.dto;


import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class StuffAssignmentResponseDto extends RecordableDeleteEntityResponseDto {
    private Long idStuffAssignment;
    private StuffDto stuff;
    private MemberResponseDto member;

}
