package cz.cvut.fit.kvasvojt.sinis.member.controller.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UniversityCreateDto {

    @NotBlank(message = "University cannot be blank")
    private String university;

    @NotBlank(message = "University english cannot be blank")
    private String universityEn;
}
