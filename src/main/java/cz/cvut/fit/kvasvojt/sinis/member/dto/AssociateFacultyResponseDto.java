package cz.cvut.fit.kvasvojt.sinis.member.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class AssociateFacultyResponseDto extends RecordableDeleteEntityResponseDto {

    private Long idAssociateFaculty;
    private MemberResponseDto member;
    private FacultyResponseDto faculty;
}
