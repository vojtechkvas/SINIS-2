package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class OfflineVotesPostDto extends CreatedDeletedGetDto {

    @PositiveOrZero(message = "voteCounter cannot be negative")
    private Integer voteCounter;

    @PositiveOrZero(message = "priorityForResultOrder cannot be negative")
    private Integer priorityForResultOrder;
}
