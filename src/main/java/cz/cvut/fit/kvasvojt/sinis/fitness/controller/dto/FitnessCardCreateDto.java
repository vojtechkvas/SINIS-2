package cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedAndMemberCreateDto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class FitnessCardCreateDto extends CreatedAndMemberCreateDto {

    @NotBlank(message = "Card print cannot be blank.")
    private String cardPrint;

}
