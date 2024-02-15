package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class BlockMembershipGetDto extends CreatedDeletedGetDto {

    private MembershipTypeEnum membershipType;

    private String messageForBlockMember;

    private LocalDateTime blockedTo;

}
