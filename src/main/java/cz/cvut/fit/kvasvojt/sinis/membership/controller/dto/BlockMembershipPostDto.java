package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.Date;

@Data
public class BlockMembershipPostDto extends CreatedPostDto {

    @NotNull(message = "Membership type cannot be blank.")
    private MembershipTypeEnum membershipType;

    @NotBlank(message = "Message for block member cannot be blank.")
    private String messageForBlockMember;

    @NotNull(message = "Blocked end cannot be blank.")
    private Date blockedEnd;

    @AssertTrue(message = "Blocked end must be in the future.")
    public boolean isBlockedEndInFuture() {
        return blockedEnd.toInstant().isAfter(Instant.from(LocalDateTime.now()));
    }

}
