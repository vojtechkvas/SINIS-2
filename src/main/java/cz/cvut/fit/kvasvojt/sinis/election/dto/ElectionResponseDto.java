package cz.cvut.fit.kvasvojt.sinis.election.dto;


import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class ElectionResponseDto extends RecordableDeleteEntityResponseDto {

    private Long idElection;
    private String description;

    private LocalDateTime candidateStart;

    private LocalDateTime candidateStop;

    private LocalDateTime candidatePublish;

    private LocalDateTime electionStart;

    private LocalDateTime electionStop;

    private LocalDateTime resultPublish;

    private Integer votersCount;

    private ElectionTypeResponseDto electionType;

}
