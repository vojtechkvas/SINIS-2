package cz.cvut.fit.kvasvojt.sinis.member.dto;


import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityAndMemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class RoleAssignmentResponseDto extends RecordableDeleteEntityAndMemberResponseDto {

    @Schema(defaultValue = "222")
    private Long idRoleAssignment;

    private RoleDto role;
}
