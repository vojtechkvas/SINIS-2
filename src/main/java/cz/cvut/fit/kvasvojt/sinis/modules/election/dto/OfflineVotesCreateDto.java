package cz.cvut.fit.kvasvojt.sinis.modules.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class OfflineVotesCreateDto extends RecordableEntityCreateDto {

    @Schema(example = "1")
    @NotNull(message = "votersCount cannot be blank")
    @PositiveOrZero(message = "voteCounter cannot be negative")
    private Integer voteCounter;

    @Schema(example = "1")
    @NotNull(message = "priorityForResultOrder cannot be blank")
    @PositiveOrZero(message = "priorityForResultOrder cannot be negative")
    private Integer priorityForResultOrder;

    @Schema(example = "{{idCandidate}}")
    @Positive(message = "idCandidate must be a positive integer.")
    @NotNull(message = "idCandidate cannot be blank.")
    private Long idCandidate;
}
