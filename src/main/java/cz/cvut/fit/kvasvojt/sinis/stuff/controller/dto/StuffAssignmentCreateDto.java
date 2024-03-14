package cz.cvut.fit.kvasvojt.sinis.stuff.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedAndMemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.enums.StuffTypeEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class StuffAssignmentCreateDto extends CreatedAndMemberCreateDto {


    @NotNull(message = "Stuff cannot be blank")
    private StuffTypeEnum stuff;
}
