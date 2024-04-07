package cz.cvut.fit.kvasvojt.sinis.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class VoteCreateDto extends RecordableEntityCreateDto {

    private List<Long> candidates = new ArrayList<>();

    @Positive(message = "idElection must be a positive integer.")
    private Long idElection;

    @Positive(message = "idMember must be a positive integer.")
    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;


    @AssertTrue(message = "Vote must have idElection xor idCandidate cannot be empty.")
    public boolean isValidBody() {

        if ((candidates.isEmpty() && idElection == null) || (!candidates.isEmpty() && idElection != null)) {
            return false;
        }
        return true;
    }
}
