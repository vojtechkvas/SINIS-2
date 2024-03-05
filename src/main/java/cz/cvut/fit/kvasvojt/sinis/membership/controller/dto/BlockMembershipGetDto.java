package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class BlockMembershipGetDto extends CreatedDeletedGetDto {

    private Long idBlockMembership;
    private MembershipTypeEnum membershipType;
    private String messageForBlockMember;
    private LocalDateTime blockedTo;

}
