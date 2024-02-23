package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;

@Data
public class CandidateGetDto extends CreatedDeletedGetDto {
    private MemberGetDto member;
    private String file;
    private Integer onlineVoteCounter;
}
