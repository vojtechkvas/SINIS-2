package cz.cvut.fit.kvasvojt.sinis.member.controller.dto;

import lombok.Data;

@Data
public class FacultyResponseDto {

    private String faculty;
    private String facultyEn;
    private UniversityCreateDto university;

}
