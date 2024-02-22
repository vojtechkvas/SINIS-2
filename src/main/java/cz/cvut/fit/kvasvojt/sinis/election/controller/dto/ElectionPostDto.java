package cz.cvut.fit.kvasvojt.sinis.election.controller.dto;


import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ValidVotersTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ElectionPostDto  extends CreatedPostDto {



    @NotNull(message = "Role cannot be blank")
    private ValidVotersTypeEnum role;
}
