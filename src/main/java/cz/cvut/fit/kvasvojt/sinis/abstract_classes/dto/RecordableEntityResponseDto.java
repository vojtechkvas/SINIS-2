package cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RecordableEntityResponseDto {

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2027-02-19T18:36:06")
    private LocalDateTime createdAt;

    private MemberResponseDto createdBy;

    @Schema(example = "Reason for creation.")
    private String createdComment;
}
