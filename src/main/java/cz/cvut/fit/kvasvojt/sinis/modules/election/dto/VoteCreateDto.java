package cz.cvut.fit.kvasvojt.sinis.modules.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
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

    @Schema(example = "[11, 55]")
    private List<Long> candidates = new ArrayList<>();

    @Schema(example = "41")
    @Positive(message = "idElection must be a positive integer.")
    private Long idElection;

    @Schema(example = "41")
    @Positive(message = "idMember must be a positive integer.")
    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;

    @Schema(hidden = true)
    @AssertTrue(message = "Vote must have idElection xor idCandidate cannot be empty.")
    public boolean isValidBody() {

        if ((candidates.isEmpty() && idElection == null) || (!candidates.isEmpty() && idElection != null)) {
            return false;
        }
        return true;
    }
}
