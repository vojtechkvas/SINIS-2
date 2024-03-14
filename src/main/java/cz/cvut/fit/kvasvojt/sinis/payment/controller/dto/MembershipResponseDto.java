package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.MemberResponseDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedResponseDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MembershipResponseDto {

    private LocalDateTime createdAt;
    private MembershipTypeResponseDto membershipType;

    private MemberResponseDto member;

    private SemesterResponseDto semester;

    private CreatedDeletedResponseDto paymentMembershipForgiveness;
}
