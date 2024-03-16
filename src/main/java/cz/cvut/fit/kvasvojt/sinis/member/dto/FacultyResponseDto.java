package cz.cvut.fit.kvasvojt.sinis.member.dto;

import lombok.Data;

@Data
public class FacultyResponseDto {

    private Long idFaculty;
    private String faculty;
    private String facultyEn;
    private UniversityCreateDto university;

}
