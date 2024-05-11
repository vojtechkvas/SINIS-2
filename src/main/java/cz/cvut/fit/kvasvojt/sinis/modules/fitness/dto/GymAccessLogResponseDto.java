package cz.cvut.fit.kvasvojt.sinis.modules.fitness.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.enums.FitnessReaderEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class GymAccessLogResponseDto extends RecordableEntityResponseDto {

    @Schema(example = "{{idGymAccessLog}}")
    private Long idGymAccessLog;

    @Schema(example = "GYM")
    private FitnessReaderEnum reader;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2025-02-18T18:36:06")
    private LocalDateTime entryAt;

    @Schema(example = "true")
    private boolean isEntry;

    private FitnessCardResponseDto fitnessCard;
}
