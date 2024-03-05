package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class AssociateFacultyGetDto extends CreatedDeletedGetDto {

    private Long idAssociateFaculty;
    private MemberGetDto member;
    private FacultyGetDto faculty;
}
