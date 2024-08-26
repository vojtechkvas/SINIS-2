package cz.cvut.fit.kvasvojt.sinis.modules.election.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class VoteResponseDto extends RecordableEntityResponseDto {

    @Schema(example = "false")
    private boolean isOnline;

    private MemberResponseDto member;

    private ElectionResponseDto election;
}
