package cz.cvut.fit.kvasvojt.sinis.election.dto;


import com.fasterxml.jackson.annotation.JsonFormat;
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

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2340-02-19T18:36:06")
    @NotNull(message = "candidateStart cannot be blank")
    private LocalDateTime candidateStart;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2341-02-19T18:36:06")
    @NotNull(message = "candidateStop cannot be blank")
    private LocalDateTime candidateStop;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2345-02-19T18:36:06")
    @NotNull(message = "electionStart cannot be blank")
    private LocalDateTime electionStart;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2346-02-19T18:36:06")
    @NotNull(message = "electionStop cannot be blank")
    private LocalDateTime electionStop;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2347-02-19T18:36:06")
    @NotNull(message = "resultPublish cannot be blank")
    private LocalDateTime resultPublish;

    @Schema(example = "41")
    @NotNull(message = "votersCount cannot be blank")
    @Positive(message = "votersCount cannot be negative")
    private Integer votersCount;

    @Schema(example = "SINCOOLKA_COUNCIL")
    @NotNull(message = "electionType cannot be blank")
    private ElectionTypeEnum electionType;

    @Schema(hidden = true)
    @AssertTrue(message = "Start of candidate must be before end of candidate.")
    public boolean isCandidateStartBeforeCandidateStop() {
        return candidateStart.isBefore(candidateStop);
    }

    @Schema(hidden = true)
    @AssertTrue(message = "Start of election must be before end of election.")
    public boolean isElectionStartBeforeElectionStop() {
        return electionStart.isBefore(electionStop);
    }

}
