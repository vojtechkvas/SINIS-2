package cz.cvut.fit.kvasvojt.sinis.member.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.BlockAccessTypeEnum;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class BlockAccessCreateDto extends MemberCreateDto {

    @NotNull(message = "blockAccessTypeEnum cannot be blank.")
    private BlockAccessTypeEnum blockAccessType;

    @NotBlank(message = "Message for block member cannot be blank.")
    private String messageForBlockMember;

    @NotNull(message = "Blocked end cannot be blank.")
    private LocalDateTime blockedEnd;

    @AssertTrue(message = "Blocked end must be in the future.")
    public boolean isBlockedEndInFuture() {
        return blockedEnd.isAfter(LocalDateTime.now());
    }

}
