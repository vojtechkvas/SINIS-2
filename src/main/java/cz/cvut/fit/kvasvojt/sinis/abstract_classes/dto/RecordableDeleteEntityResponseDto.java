package cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class RecordableDeleteEntityResponseDto extends RecordableEntityResponseDto {

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", example = "2027-02-19T18:36:06")
    private LocalDateTime deletedAt;

    private MemberResponseDto deletedBy;

    @Schema(example = "Reason for deletion.")
    private String deletedComment;
}
