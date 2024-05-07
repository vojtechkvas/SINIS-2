package cz.cvut.fit.kvasvojt.sinis.election.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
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

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2340-02-19T18:36:06")
    @NotNull(message = "candidateStart cannot be blank")
    private LocalDateTime candidateStart;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2341-02-19T18:36:06")
    @NotNull(message = "candidateStop cannot be blank")
    private LocalDateTime candidateStop;

    /*
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2342-02-19T18:36:06")
    @NotNull(message = "candidatePublish cannot be blank")
    private LocalDateTime candidatePublish;
*/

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
    private Integer votersCount;

    private ElectionTypeResponseDto electionType;
}
