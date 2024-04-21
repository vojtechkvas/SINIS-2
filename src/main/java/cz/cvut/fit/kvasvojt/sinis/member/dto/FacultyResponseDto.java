package cz.cvut.fit.kvasvojt.sinis.member.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class FacultyResponseDto {

    @Schema(defaultValue = "51")
    private Long idFaculty;

    @Schema(defaultValue = "CVUT {{$randomCity}}")
    private String faculty;

    @Schema(defaultValue = "CVUT {{$randomCity}}")
    private String facultyEn;

    private UniversityCreateDto university;

}
