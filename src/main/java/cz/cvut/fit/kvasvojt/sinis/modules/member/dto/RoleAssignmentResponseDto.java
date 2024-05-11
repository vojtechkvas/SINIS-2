package cz.cvut.fit.kvasvojt.sinis.modules.member.dto;


import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityAndMemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class RoleAssignmentResponseDto extends RecordableDeleteEntityAndMemberResponseDto {

    @Schema(example = "222")
    private Long idRoleAssignment;

    private RoleDto role;
}
