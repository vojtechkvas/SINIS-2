package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class CreatedDeletedGetDto extends CreatedGetDto {

    private LocalDateTime deletedAt;
    private MemberGetDto deletedBy;
    private String deletedComment;
}
