package cz.cvut.fit.kvasvojt.sinis.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedAndMemberCreateDto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CandidateCreateDto extends CreatedAndMemberCreateDto {

    @Positive(message = "idElection must be a positive integer.")
    @NotNull(message = "idElection cannot be blank.")
    private Long idElection;

}
