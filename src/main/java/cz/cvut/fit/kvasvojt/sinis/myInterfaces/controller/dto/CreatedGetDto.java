package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreatedGetDto {

    private LocalDateTime createdAt;

    private MemberGetDto createdBy;

    private String createdComment;
}
