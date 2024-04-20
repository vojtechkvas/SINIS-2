package cz.cvut.fit.kvasvojt.sinis.member.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.BlockAccessTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class BlockAccessCreateDto extends MemberCreateDto {

    @Schema(defaultValue = "NETWORK_ACCESS")
    private BlockAccessTypeEnum blockAccessType;

    @Schema(defaultValue = "He complain too much.")
    private String messageForBlockMember;

    @Schema(defaultValue = "2026-04-06T18:36:06", example = "2026-04-06T18:36:06", format = "date-time")
    @NotNull(message = "Blocked end cannot be blank.")
    private LocalDateTime blockedEnd;

    @AssertTrue(message = "Blocked end must be in the future.")
    public boolean isBlockedEndInFuture() {
        return blockedEnd.isAfter(LocalDateTime.now());
    }

}
