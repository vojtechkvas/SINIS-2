package cz.cvut.fit.kvasvojt.sinis.member.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import lombok.Data;

@Data
public class RoleDto {

    private RoleTypeEnum type;

    private String description;

}
