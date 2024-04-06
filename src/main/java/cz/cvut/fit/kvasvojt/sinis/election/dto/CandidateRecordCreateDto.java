package cz.cvut.fit.kvasvojt.sinis.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberRecordCreateDto;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CandidateRecordCreateDto extends MemberRecordCreateDto {

    @Positive(message = "idElection must be a positive integer.")
    @NotNull(message = "idElection cannot be blank.")
    private Long idElection;

}
