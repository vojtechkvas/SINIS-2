package cz.cvut.fit.kvasvojt.sinis.stuff.controller.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class StuffAssignmentGetDto {

    private LocalDateTime createdAt;

    @JsonIgnore
    private MemberGetDto createdBy;

    private String createdComment;

    private LocalDateTime deletedAt;

    private Member deletedBy;

    private String deletedComment;

    private StuffDto stuff;

}
