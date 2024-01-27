package cz.cvut.fit.kvasvojt.sinis.membership.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.enums.RoleTypeEnum;
import lombok.Data;

@Data
public class RoleDto {

    private RoleTypeEnum type;

    private String description;

}
