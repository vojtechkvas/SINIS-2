package cz.cvut.fit.kvasvojt.sinis.member.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.BlockAccessTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class BlockAccessCreateDto extends MemberCreateDto {

    @Schema(example = "NETWORK_ACCESS")
    private BlockAccessTypeEnum blockAccessType;

    @Schema(example = "He complain too much.")
    private String messageForBlockMember;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    @Schema(type = "string", format = "date-time", example = "2044-04-26T15:30:00")
    @NotNull(message = "Blocked end cannot be blank.")
    private LocalDateTime blockedEnd;

    @Schema(hidden = true)
    @AssertTrue(message = "Blocked end must be in the future.")
    public boolean isBlockedEndInFuture() {
        return blockedEnd.isAfter(LocalDateTime.now());
    }

}
