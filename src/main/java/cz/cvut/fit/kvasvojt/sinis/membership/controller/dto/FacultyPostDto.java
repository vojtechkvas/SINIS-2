package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class FacultyPostDto {
    @NotBlank(message = "Faculty cannot be blank")
 //   @Size(max = 3, message = "countryShort must be at most 2 characters long")
    private String faculty;

    @NotBlank(message = "Faculty english cannot be blank")
    private String facultyEn;


}
