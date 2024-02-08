package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.MembershipTypeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.Date;

@Data
public class BlockMembershipGetDto extends CreatedDeletedGetDto {

    private MembershipTypeEnum membershipType;

    private String messageForBlockMember;

    private Date blockedTo;

}
