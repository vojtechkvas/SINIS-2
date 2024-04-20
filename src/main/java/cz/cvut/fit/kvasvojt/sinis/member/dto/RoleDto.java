package cz.cvut.fit.kvasvojt.sinis.member.dto;

import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class RoleDto {

    @Schema(defaultValue = "ROLE_NET_ADMIN")
    private RoleTypeEnum type;

    @Schema(defaultValue = "Take cares of network.")
    private String description;

}
