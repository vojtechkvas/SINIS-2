package cz.cvut.fit.kvasvojt.sinis.member.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class AssociateFacultyResponseDto extends CreatedDeletedResponseDto {

    private Long idAssociateFaculty;
    private MemberResponseDto member;
    private FacultyResponseDto faculty;
}
