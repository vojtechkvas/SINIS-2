package cz.cvut.fit.kvasvojt.sinis.member.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class AssociateFacultyResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(defaultValue = "100")
    private Long idAssociateFaculty;
    private MemberResponseDto member;
    private FacultyResponseDto faculty;
}
