package cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class CreatedDeletedAndMemberGetDto extends CreatedDeletedGetDto {

    private MemberGetDto member;
}
