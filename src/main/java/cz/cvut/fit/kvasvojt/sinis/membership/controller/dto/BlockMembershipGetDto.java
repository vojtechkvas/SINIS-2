package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.MembershipTypeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class BlockMembershipGetDto extends CreatedDeletedGetDto {

    @NotBlank(message = "Membership type cannot be blank")
    private MembershipTypeEnum membershipType;

    @NotBlank(message = "Message for block member cannot be blank")
    private String messageForBlockMember;

    @Positive(message = "Block minutes must be a positive integer.")
    private int blockMinutes;

}
