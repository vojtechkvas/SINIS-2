package cz.cvut.fit.kvasvojt.sinis.fitness.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedResponseDto;
import cz.cvut.fit.kvasvojt.sinis.fitness.domain.enums.FitnessReaderEnum;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class GymAccessLogResponseDto extends CreatedResponseDto {

    private Long idGymAccessLog;
    private String cardPrint;
    private FitnessReaderEnum reader;
    private LocalDateTime entryAt;
    private boolean isEntry;
    private FitnessCardResponseDto fitnessCard;

}
