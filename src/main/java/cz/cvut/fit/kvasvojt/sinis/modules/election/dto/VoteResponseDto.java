package cz.cvut.fit.kvasvojt.sinis.modules.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class VoteResponseDto extends RecordableEntityResponseDto {

    @Schema(example = "false")
    private Boolean isOnline;

    @Schema(example = "1")
    private MemberResponseDto member;

    @Schema(example = "1")
    private ElectionResponseDto election;
}
