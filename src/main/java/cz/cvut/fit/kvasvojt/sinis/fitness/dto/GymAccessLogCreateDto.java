package cz.cvut.fit.kvasvojt.sinis.fitness.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.enums.FitnessReaderEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class GymAccessLogCreateDto extends RecordableEntityCreateDto {

    private String cardPrint;

    @NotNull(message = "Reader cannot be blank.")
    private FitnessReaderEnum reader;

    @NotNull(message = "Card print cannot be blank.")
    private LocalDateTime entryAt;


    @NotNull(message = "Entry cannot be blank.")
    private boolean isEntry;

}
