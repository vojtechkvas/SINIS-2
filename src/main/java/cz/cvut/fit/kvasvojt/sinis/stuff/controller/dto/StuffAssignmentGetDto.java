package cz.cvut.fit.kvasvojt.sinis.stuff.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.MemberGetDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedDeletedGetDto;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class StuffAssignmentGetDto extends CreatedDeletedGetDto {
    private Long idStuffAssignment;
    private StuffDto stuff;
    private MemberGetDto member;

}
