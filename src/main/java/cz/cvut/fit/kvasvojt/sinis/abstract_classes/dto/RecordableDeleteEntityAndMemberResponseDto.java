package cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto;

import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class RecordableDeleteEntityAndMemberResponseDto extends RecordableDeleteEntityResponseDto {

    private MemberResponseDto member;
}
