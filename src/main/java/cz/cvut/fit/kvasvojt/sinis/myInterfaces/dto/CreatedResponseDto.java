package cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto;

import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberResponseDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CreatedResponseDto {

    private LocalDateTime createdAt;
    private MemberResponseDto createdBy;
    private String createdComment;
}
