package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class RoleAssignmentGetDto {

    private LocalDateTime createdAt;

    @JsonIgnore
    private MemberGetDto createdBy;

    private String createdComment;

    private LocalDateTime deletedAt;

    private MemberGetDto deletedBy;

    private String deletedComment;

    private RoleDto role;


}
