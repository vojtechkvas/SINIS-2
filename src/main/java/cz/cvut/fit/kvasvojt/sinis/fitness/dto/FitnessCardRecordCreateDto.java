package cz.cvut.fit.kvasvojt.sinis.fitness.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberRecordCreateDto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class FitnessCardRecordCreateDto extends MemberRecordCreateDto {

    @NotBlank(message = "Card print cannot be blank.")
    private String cardPrint;

}
