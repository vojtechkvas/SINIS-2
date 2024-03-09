package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import lombok.Data;

@Data
public class FacultyGetDto {

    private String faculty;
    private String facultyEn;
    private UniversityPostDto university;

}
