package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RoleAssignmentGetDto {

    private Long idRoleAssignment;
    private LocalDateTime createdAt;

    @JsonIgnore
    private MemberGetDto createdBy;
    private String createdComment;
    private LocalDateTime deletedAt;
    private MemberGetDto deletedBy;
    private String deletedComment;
    private RoleDto role;
}
