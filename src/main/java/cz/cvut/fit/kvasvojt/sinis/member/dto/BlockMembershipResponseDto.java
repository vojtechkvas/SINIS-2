package cz.cvut.fit.kvasvojt.sinis.member.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityAndMemberResponseDto;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.MembershipTypeResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class BlockMembershipResponseDto extends RecordableDeleteEntityAndMemberResponseDto {

    private Long idBlockMembership;
    private MembershipTypeResponseDto membershipType;
    private String messageForBlockMember;
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime blockedEnd;

}
