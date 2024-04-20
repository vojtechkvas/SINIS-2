package cz.cvut.fit.kvasvojt.sinis.member.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UniversityCreateDto {


    @Schema(defaultValue = "CVUT {{countryShort3Chars}}")
    @NotBlank(message = "University cannot be blank")
    private String university;


    @Schema(defaultValue = "CVUT {{countryShort3Chars}}")
    @NotBlank(message = "University english cannot be blank")
    private String universityEn;
}
