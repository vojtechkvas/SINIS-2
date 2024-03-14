package cz.cvut.fit.kvasvojt.sinis.member.controller.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RoleAssignmentResponseDto {

    private Long idRoleAssignment;
    private LocalDateTime createdAt;

    @JsonIgnore
    private MemberResponseDto createdBy;
    private String createdComment;
    private LocalDateTime deletedAt;
    private MemberResponseDto deletedBy;
    private String deletedComment;
    private RoleDto role;
}
