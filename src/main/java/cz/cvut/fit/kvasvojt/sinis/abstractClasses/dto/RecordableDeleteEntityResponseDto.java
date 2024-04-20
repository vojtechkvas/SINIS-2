package cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class RecordableDeleteEntityResponseDto extends RecordableEntityResponseDto {

    @Schema(defaultValue = "2024-04-19T20:18:10")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime deletedAt;
    private MemberResponseDto deletedBy;
    @Schema(defaultValue = "Reason for deletion.")
    private String deletedComment;
}
