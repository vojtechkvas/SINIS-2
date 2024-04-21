package cz.cvut.fit.kvasvojt.sinis.fitness.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.enums.FitnessReaderEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class GymAccessLogResponseDto extends RecordableEntityResponseDto {

    @Schema(example = "{{idGymAccessLog}}")
    private Long idGymAccessLog;

    @Schema(example = "{{randomChars}}")
    private String cardPrint;

    @Schema(example = "GYM")
    private FitnessReaderEnum reader;

    @Schema(defaultValue = "2024-04-19T20:18:10")
    private LocalDateTime entryAt;

    @Schema(defaultValue = "true")
    private boolean isEntry;

    private FitnessCardResponseDto fitnessCard;
}
