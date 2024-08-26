package cz.cvut.fit.kvasvojt.sinis.modules.stuff.dto;


import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.stuff.domain.enums.StuffTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class StuffAssignmentCreateDto extends MemberCreateDto {

    @Schema(example = "CUP")
    @NotNull(message = "Stuff cannot be blank")
    private StuffTypeEnum stuff;
}
