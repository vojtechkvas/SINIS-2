package cz.cvut.fit.kvasvojt.sinis.member.dto;


import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class RoleAssignmentCreateDto extends MemberCreateDto {

    @Schema(defaultValue = "ROLE_NET_ADMIN")
    @NotNull(message = "Role cannot be blank")
    private RoleTypeEnum role;
}
