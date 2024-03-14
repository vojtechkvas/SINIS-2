package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedCreateDto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class SocketCreateDto extends CreatedCreateDto {

    @NotBlank(message = "Name cannot be blank.")
    private String name;

}
