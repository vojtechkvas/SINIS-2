package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberResponseDto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MembershipResponseDto {

    private LocalDateTime createdAt;
    private MembershipTypeResponseDto membershipType;

    private MemberResponseDto member;

    private SemesterResponseDto semester;

    private RecordableDeleteEntityResponseDto paymentMembershipForgiveness;
}
