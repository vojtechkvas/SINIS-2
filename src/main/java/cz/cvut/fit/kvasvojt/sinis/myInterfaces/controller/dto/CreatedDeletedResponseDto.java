package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.MemberResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class CreatedDeletedResponseDto extends CreatedResponseDto {

    private LocalDateTime deletedAt;
    private MemberResponseDto deletedBy;
    private String deletedComment;
}
