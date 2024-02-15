package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import lombok.Data;

@Data
public class MembershipGetDtoWithoutPaymentMembershipForgivenessGetDto   {

    private MembershipTypeGetDto membershipType;

    private MemberGetDto member;

    private SemesterGetDto semester;


}
