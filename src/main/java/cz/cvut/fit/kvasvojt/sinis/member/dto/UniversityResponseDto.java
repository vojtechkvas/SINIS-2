package cz.cvut.fit.kvasvojt.sinis.member.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UniversityResponseDto {

    @Schema(defaultValue = "66")
    private Long idUniversity;

    @Schema(defaultValue = "CVUT {{$randomCity}}")
    @NotBlank(message = "University cannot be blank")
    private String university;

    @Schema(defaultValue = "CVUT {{$randomCity}}")
    @NotBlank(message = "University english cannot be blank")
    private String universityEn;

}
