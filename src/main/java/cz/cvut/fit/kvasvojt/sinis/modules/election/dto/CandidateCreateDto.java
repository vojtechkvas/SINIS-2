package cz.cvut.fit.kvasvojt.sinis.modules.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.web.multipart.MultipartFile;

@EqualsAndHashCode(callSuper = true)
@Data
public class CandidateCreateDto extends MemberCreateDto {

    @Schema(example = "58")
    @Positive(message = "idElection must be a positive integer.")
    @NotNull(message = "idElection cannot be blank.")
    private Long idElection;

    @Schema(example = "example.pdf")
    @NotNull(message = "file cannot be blank.")
    MultipartFile file;

}
