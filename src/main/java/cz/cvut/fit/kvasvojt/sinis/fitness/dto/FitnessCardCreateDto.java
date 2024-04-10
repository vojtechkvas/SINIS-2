package cz.cvut.fit.kvasvojt.sinis.fitness.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberCreateDto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class FitnessCardCreateDto extends MemberCreateDto {

    @NotBlank(message = "Card print cannot be blank.")
    private String cardPrint;

}
