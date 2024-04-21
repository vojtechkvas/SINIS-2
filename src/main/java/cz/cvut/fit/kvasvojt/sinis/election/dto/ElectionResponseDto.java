package cz.cvut.fit.kvasvojt.sinis.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class ElectionResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "1")
    private Long idElection;

    @Schema(example = "New election, because of resignation")
    private String description;

    @Schema(example = "2023-12-14T12:00:00Z")
    private LocalDateTime candidateStart;

    @Schema(example = "2025-12-14T12:00:00Z")
    private LocalDateTime candidateStop;

    @Schema(example = "2023-12-14T12:00:00Z")
    private LocalDateTime candidatePublish;

    @Schema(example = "2023-12-14T12:00:00Z")
    private LocalDateTime electionStart;

    @Schema(example = "2025-12-14T12:00:00Z")
    private LocalDateTime electionStop;

    @Schema(example = "2023-12-14T12:00:00Z")
    private LocalDateTime resultPublish;

    @Schema(example = "41")
    private Integer votersCount;

    @Schema(example = "DIRECT")
    private ElectionTypeResponseDto electionType;
}
