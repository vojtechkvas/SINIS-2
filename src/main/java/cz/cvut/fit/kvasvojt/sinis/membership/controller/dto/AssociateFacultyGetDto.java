package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;

@Data
public class AssociateFacultyGetDto extends CreatedDeletedGetDto {

    private MemberGetDto member;
    private FacultyGetDto faculty;
}
