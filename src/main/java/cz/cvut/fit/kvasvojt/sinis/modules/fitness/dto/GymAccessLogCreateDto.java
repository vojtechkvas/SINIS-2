package cz.cvut.fit.kvasvojt.sinis.modules.fitness.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.fitness.domain.enums.FitnessReaderEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class GymAccessLogCreateDto extends RecordableEntityCreateDto {

    @NotNull(message = "cardPrint cannot be blank.")
    @Schema(example = "{{cardPrint}}")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String cardPrint;

    @Schema(example = "GYM")
    @NotNull(message = "Reader cannot be blank.")
    private FitnessReaderEnum reader;


    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2025-02-18T18:36:06")
    @NotNull(message = "Card print cannot be blank.")
    private LocalDateTime entryAt;

    @Schema(example = "false")
    @NotNull(message = "Entry cannot be blank.")
    private boolean isEntry;

}
