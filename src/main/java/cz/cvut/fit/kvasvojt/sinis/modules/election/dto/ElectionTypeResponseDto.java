package cz.cvut.fit.kvasvojt.sinis.modules.election.dto;

import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.enums.ElectionTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class ElectionTypeResponseDto {

    @Schema(example = "SINKULEHO_REPRESENTATIVE")
    private ElectionTypeEnum type;

    @Schema(example = "Election of sinkuleho representative")
    private String description;

    @Schema(example = "5.0")
    private Double minPercentage;

    @Schema(example = "1")
    private Double maxVotesPerUser;

}
