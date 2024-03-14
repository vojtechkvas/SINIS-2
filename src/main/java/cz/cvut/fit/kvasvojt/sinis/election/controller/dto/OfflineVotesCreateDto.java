package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedCreateDto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class OfflineVotesCreateDto extends CreatedCreateDto {

    @NotNull(message = "votersCount cannot be blank")
    @PositiveOrZero(message = "voteCounter cannot be negative")
    private Integer voteCounter;

    @NotNull(message = "priorityForResultOrder cannot be blank")
    @PositiveOrZero(message = "priorityForResultOrder cannot be negative")
    private Integer priorityForResultOrder;
}
