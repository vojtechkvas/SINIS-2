package cz.cvut.fit.kvasvojt.sinis.stuff.dto;


import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberRecordCreateDto;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.enums.StuffTypeEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class StuffAssignmentRecordCreateDto extends MemberRecordCreateDto {

    @NotNull(message = "Stuff cannot be blank")
    private StuffTypeEnum stuff;
}
