package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MembershipGetDto {

    private LocalDateTime createdAt;
    private MembershipTypeGetDto membershipType;

    private MemberGetDto member;

    private SemesterGetDto semester;

    private CreatedDeletedGetDto paymentMembershipForgiveness;
}
