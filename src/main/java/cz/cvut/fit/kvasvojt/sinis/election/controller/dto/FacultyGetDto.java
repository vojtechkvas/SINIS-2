package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import lombok.Data;

@Data
public class FacultyGetDto {

    private String faculty;
    private String facultyEn;
    private UniversityDto university;

}
