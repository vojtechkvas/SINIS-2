package cz.cvut.fit.kvasvojt.sinis.election.dto;


import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ElectionTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class ElectionCreateDto extends RecordableEntityCreateDto {

    @Schema(example = "New election, because of resignation")
    @NotBlank(message = "description cannot be blank")
    private String description;

    @Schema(example = "2023-12-14T12:00:00Z")
    @NotNull(message = "candidateStart cannot be blank")
    private LocalDateTime candidateStart;

    @Schema(example = "2025-12-14T12:00:00Z")
    @NotNull(message = "candidateStop cannot be blank")
    private LocalDateTime candidateStop;

    @Schema(example = "2023-12-14T12:00:00Z")
    @NotNull(message = "candidatePublish cannot be blank")
    private LocalDateTime candidatePublish;

    @Schema(example = "2023-12-14T12:00:00Z")
    @NotNull(message = "electionStart cannot be blank")
    private LocalDateTime electionStart;

    @Schema(example = "2025-12-14T12:00:00Z")
    @NotNull(message = "electionStop cannot be blank")
    private LocalDateTime electionStop;

    @Schema(example = "2023-12-14T12:00:00Z")
    @NotNull(message = "resultPublish cannot be blank")
    private LocalDateTime resultPublish;

    @Schema(example = "41")
    @NotNull(message = "votersCount cannot be blank")
    @Positive(message = "votersCount cannot be negative")
    private Integer votersCount;

    @Schema(example = "SINCOOLKA_COUNCIL")
    @NotNull(message = "validVoters cannot be blank")
    private ElectionTypeEnum validVoters;


    @Schema(hidden = true)
    @AssertTrue(message = "Start of candidate must be before end of  candidate.")
    public boolean isCandidateStartBeforeCandidateStop() {
        return candidateStart.isBefore(candidateStop);
    }

    @Schema(hidden = true)
    @AssertTrue(message = "Stop of candidate must be before start of election.")
    public boolean isCandidateStopBeforeElectionStart() {
        return candidateStop.isBefore(electionStart);
    }

    @Schema(hidden = true)
    @AssertTrue(message = "Start of election must be before end of election.")
    public boolean isElectionStartBeforeElectionStop() {
        return electionStart.isBefore(electionStop);
    }

}
