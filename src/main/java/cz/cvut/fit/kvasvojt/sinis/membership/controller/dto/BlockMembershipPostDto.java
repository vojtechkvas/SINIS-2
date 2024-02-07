package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.MembershipTypeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BlockMembershipPostDto extends CreatedPostDto {

    @NotNull(message = "Membership type cannot be blank")
    private MembershipTypeEnum membershipType;

    @NotBlank(message = "Message for block member cannot be blank")
    private String messageForBlockMember;

}
