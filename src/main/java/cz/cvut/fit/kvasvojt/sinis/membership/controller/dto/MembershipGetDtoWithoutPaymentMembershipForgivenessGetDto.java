package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import lombok.Data;

@Data
public class MembershipGetDtoWithoutPaymentMembershipForgivenessGetDto   {

    private MembershipTypeGetDto membershipType;

    private MemberGetDto member;

    private SemesterGetDto semester;


}
