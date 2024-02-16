package cz.cvut.fit.kvasvojt.sinis.fitness.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.fitness.domain.enums.FitnessReaderEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import jakarta.persistence.Column;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class GymAccessLogPostDto extends CreatedPostDto {

    private String cardPrint;

    @NotNull(message = "Reader cannot be blank.")
    private FitnessReaderEnum reader;

    @NotNull(message = "Card print cannot be blank.")
    private LocalDateTime entryAt;


    @NotNull(message = "Entry cannot be blank.")
    private boolean isEntry;

}
