package cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.fitness.domain.enums.FitnessReaderEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedResponseDto;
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

}
