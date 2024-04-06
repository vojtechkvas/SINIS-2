package cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberResponseDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RecordableEntityResponseDto {

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;
    private MemberResponseDto createdBy;
    private String createdComment;
}
