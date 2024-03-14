package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.MemberResponseDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreatedResponseDto {

    private LocalDateTime createdAt;
    private MemberResponseDto createdBy;
    private String createdComment;
}
