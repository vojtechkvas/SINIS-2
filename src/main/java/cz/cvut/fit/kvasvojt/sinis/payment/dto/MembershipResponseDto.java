package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MembershipResponseDto {

    @Schema(example = "2023-12-14T12:00:00Z")
    private LocalDateTime createdAt;
    private MembershipTypeResponseDto membershipType;

    private MemberResponseDto member;

    private SemesterResponseDto semester;

    private RecordableDeleteEntityResponseDto paymentMembershipForgiveness;
}
