package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Date;

@Data
public class CreatedDeletedGetDto {

    private LocalDateTime createdAt;

    private MemberGetDto createdBy;

    private String createdComment;

    private LocalDateTime deletedAt;

    private MemberGetDto deletedBy;

    private String deletedComment;
}
