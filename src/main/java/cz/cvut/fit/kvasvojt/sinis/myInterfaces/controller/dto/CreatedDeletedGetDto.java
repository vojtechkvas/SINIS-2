package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import lombok.Data;
import java.util.Date;

@Data
public class CreatedDeletedGetDto {

    private Date createdAt;

    private MemberGetDto createdBy;

    private String createdComment;

    private Date deletedAt;

    private MemberGetDto deletedBy;

    private String deletedComment;
}
