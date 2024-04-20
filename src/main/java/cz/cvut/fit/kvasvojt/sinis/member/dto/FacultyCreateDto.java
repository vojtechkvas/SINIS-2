package cz.cvut.fit.kvasvojt.sinis.member.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class FacultyCreateDto {

    @Schema(defaultValue = "11")
    @Positive(message = "idUniversity must be a positive integer.")
    @NotNull(message = "idUniversity cannot be blank.")
    private Long idUniversity;

    @Schema(defaultValue = "FIT {{$randomCity}}")
    @NotBlank(message = "Faculty cannot be blank")
    //   @Size(max = 3, message = "countryShort must be at most 2 characters long")
    private String faculty;

    @Schema(defaultValue = "FIT {{$randomCity}}")
    @NotBlank(message = "Faculty english cannot be blank")
    private String facultyEn;


}
