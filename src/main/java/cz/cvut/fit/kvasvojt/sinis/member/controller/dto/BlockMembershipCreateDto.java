package cz.cvut.fit.kvasvojt.sinis.member.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedCreateDto;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class BlockMembershipCreateDto extends CreatedCreateDto {

    @NotNull(message = "Membership type cannot be blank.")
    private MembershipTypeEnum membershipType;

    @NotBlank(message = "Message for block member cannot be blank.")
    private String messageForBlockMember;

    @NotNull(message = "Blocked end cannot be blank.")
    private LocalDateTime blockedEnd;

    @AssertTrue(message = "Blocked end must be in the future.")
    public boolean isBlockedEndInFuture() {
        return blockedEnd.isAfter(LocalDateTime.now());
    }

}
