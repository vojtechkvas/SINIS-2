package cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class FitnessCardPostDto extends CreatedPostDto {

    @NotBlank(message = "Card print cannot be blank.")
    private String cardPrint;

}
