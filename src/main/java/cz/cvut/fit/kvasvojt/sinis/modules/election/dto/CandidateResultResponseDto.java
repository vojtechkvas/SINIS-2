package cz.cvut.fit.kvasvojt.sinis.modules.election.dto;

import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class CandidateResultResponseDto {

    private MemberResponseDto member;

    @Schema(example = "1")
    private Integer onlineVoteCounter;

    @Schema(example = "1")
    private Integer offlineVoteCounter;

    @Schema(example = "false")
    private boolean isElected;

    @Schema(example = "4.878048780487805")
    private Double percentage;

    @Schema(example = "1")
    private Integer priorityForResultOrder;
}
