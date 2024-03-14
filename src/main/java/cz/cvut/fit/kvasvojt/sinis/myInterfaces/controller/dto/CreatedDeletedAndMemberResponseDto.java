package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.member.controller.dto.MemberResponseDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CreatedDeletedAndMemberResponseDto extends CreatedDeletedResponseDto {

    private MemberResponseDto member;
}
