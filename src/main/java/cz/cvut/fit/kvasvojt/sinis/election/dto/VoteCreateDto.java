package cz.cvut.fit.kvasvojt.sinis.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class VoteCreateDto extends RecordableEntityCreateDto {

    @Positive(message = "idCandidate must be a positive integer.")
    private Long idCandidate;

    @Positive(message = "idElection must be a positive integer.")
    private Long idElection;

    @Positive(message = "idMember must be a positive integer.")
    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;


    @AssertTrue(message = "Vote must have idElection xor idCandidate.")
    public boolean isValidBody() {

        if ((idCandidate == null && idElection == null) || (idCandidate != null && idElection != null)) {
            return false;
        }
        return true;
    }
}
