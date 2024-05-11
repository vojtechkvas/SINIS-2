package cz.cvut.fit.kvasvojt.sinis.modules.stuff.dto;


import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityResponseDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberResponseDto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class StuffAssignmentResponseDto extends RecordableDeleteEntityResponseDto {

    @Schema(example = "151515")
    private Long idStuffAssignment;

    @Schema(example = "CUP")
    private StuffDto stuff;

    private MemberResponseDto member;

}
