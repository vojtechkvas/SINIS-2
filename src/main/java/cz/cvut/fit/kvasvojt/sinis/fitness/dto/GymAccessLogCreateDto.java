package cz.cvut.fit.kvasvojt.sinis.fitness.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.enums.FitnessReaderEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class GymAccessLogCreateDto extends RecordableEntityCreateDto {

    @Schema(example = "{{randomChars}}")
    private String cardPrint;

    @Schema(example = "GYM")
    @NotNull(message = "Reader cannot be blank.")
    private FitnessReaderEnum reader;


    @Schema(defaultValue = "2024-04-19T20:18:10")
    @NotNull(message = "Card print cannot be blank.")
    private LocalDateTime entryAt;

    @Schema(example = "false")
    @NotNull(message = "Entry cannot be blank.")
    private boolean isEntry;

}
