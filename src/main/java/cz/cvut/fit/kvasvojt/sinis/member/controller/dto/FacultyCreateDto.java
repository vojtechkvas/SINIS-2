package cz.cvut.fit.kvasvojt.sinis.member.controller.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class FacultyCreateDto {
    @NotBlank(message = "Faculty cannot be blank")
 //   @Size(max = 3, message = "countryShort must be at most 2 characters long")
    private String faculty;

    @NotBlank(message = "Faculty english cannot be blank")
    private String facultyEn;


}
