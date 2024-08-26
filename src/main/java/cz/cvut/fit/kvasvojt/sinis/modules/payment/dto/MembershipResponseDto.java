package cz.cvut.fit.kvasvojt.sinis.modules.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableDeleteEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberResponseDto;
import lombok.Data;

@Data
public class MembershipResponseDto {

    private MembershipTypeResponseDto membershipType;

    private MemberResponseDto member;

    private SemesterResponseDto semester;

    private RecordableDeleteEntityResponseDto paymentMembershipForgiveness;
}
