package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UniversityPostDto {

    @NotBlank(message = "University cannot be blank")
    private String university;

    @NotBlank(message = "University english cannot be blank")
    private String universityEn;
}
