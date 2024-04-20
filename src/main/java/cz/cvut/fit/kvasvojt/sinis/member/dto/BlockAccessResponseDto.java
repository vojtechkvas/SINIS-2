package cz.cvut.fit.kvasvojt.sinis.member.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityAndMemberResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.BlockAccessTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class BlockAccessResponseDto extends RecordableDeleteEntityAndMemberResponseDto {

    @Schema(defaultValue = "1")
    private Long idBlockAccess;

    @Schema(defaultValue = "NETWORK_ACCESS")
    private BlockAccessTypeEnum blockAccessType;

    @Schema(defaultValue = "You complain too much.")
    private String messageForBlockMember;

    @Schema(defaultValue = "2026-04-06T18:36:06")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime blockedEnd;
}
