package cz.cvut.fit.kvasvojt.sinis.member.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class BlockMembershipResponseDto extends CreatedDeletedResponseDto {

    private Long idBlockMembership;
    private MembershipTypeEnum membershipType;
    private String messageForBlockMember;
    private LocalDateTime blockedTo;

}
