package cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.fitness.domain.enums.FitnessReaderEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedCreateDto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class GymAccessLogCreateDto extends CreatedCreateDto {

    private String cardPrint;

    @NotNull(message = "Reader cannot be blank.")
    private FitnessReaderEnum reader;

    @NotNull(message = "Card print cannot be blank.")
    private LocalDateTime entryAt;


    @NotNull(message = "Entry cannot be blank.")
    private boolean isEntry;

}
