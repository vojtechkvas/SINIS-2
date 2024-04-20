package cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RecordableEntityResponseDto {

    @Schema(defaultValue = "2024-04-19T20:18:10")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime createdAt;
    private MemberResponseDto createdBy;
    @Schema(defaultValue = "Reason for creation.")
    private String createdComment;
}
