package cz.cvut.fit.kvasvojt.sinis.election.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class VoteResponseDto {

    @Schema(example = "false")
    private Boolean isOnline;

}
