package cz.cvut.fit.kvasvojt.sinis.election.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.CreatedAndMemberCreateDto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CandidateCreateDto extends CreatedAndMemberCreateDto {

    @NotBlank(message = "description cannot be blank")
    private String file;
}
