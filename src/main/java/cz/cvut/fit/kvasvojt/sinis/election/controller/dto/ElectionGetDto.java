package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ElectionGetDto extends CreatedDeletedGetDto {

    private String description;

    private LocalDateTime candidateStart;

    private LocalDateTime candidateStop;

    private LocalDateTime candidatePublish;

    private LocalDateTime electionStart;

    private LocalDateTime electionStop;

    private LocalDateTime resultPublish;

    private Integer votersCount;

    private ValidVotersGetDto validVotersGetDto;



}
