package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberResponseDto;
import lombok.Data;

@Data
public class MembershipWithoutPaymentMembershipForgivenessResponseDto   {

    private MembershipTypeResponseDto membershipType;

    private MemberResponseDto member;

    private SemesterResponseDto semester;


}
