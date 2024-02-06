package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;


import lombok.Data;

@Data
public class AssociateFacultyGetDto extends CreatedDeletedGetDto {

    private  MemberGetDto member;
    private FacultyGetDto faculty;
}
