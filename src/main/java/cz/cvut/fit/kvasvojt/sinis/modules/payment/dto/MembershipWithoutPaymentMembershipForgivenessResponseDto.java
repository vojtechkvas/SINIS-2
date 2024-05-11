package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberResponseDto;
import lombok.Data;

@Data
public class MembershipWithoutPaymentMembershipForgivenessResponseDto {

    private MembershipTypeResponseDto membershipType;

    private MemberResponseDto member;

    private SemesterResponseDto semester;


}
