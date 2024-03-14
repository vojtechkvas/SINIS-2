package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ElectionTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedCreateDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class ElectionCreateDto  extends CreatedCreateDto {


    @NotBlank(message = "description cannot be blank")
    private String description;

    @NotNull(message = "candidateStart cannot be blank")
    private LocalDateTime candidateStart;

    @NotNull(message = "candidateStop cannot be blank")
    private LocalDateTime candidateStop;

    @NotNull(message = "candidatePublish cannot be blank")
    private LocalDateTime candidatePublish;

    @NotNull(message = "candidateStop cannot be blank")
    private LocalDateTime electionStart;

    @NotNull(message = "electionStop cannot be blank")
    private LocalDateTime electionStop;

    @NotNull(message = "resultPublish cannot be blank")
    private LocalDateTime resultPublish;

    @NotNull(message = "votersCount cannot be blank")
    @Positive(message = "votersCount cannot be negative")
    private Integer votersCount;

    @NotNull(message = "validVoters cannot be blank")
    private ElectionTypeEnum validVoters;
}
