package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class SocketPostDto extends CreatedPostDto {

    @NotBlank(message = "Name cannot be blank.")
    private String name;
/*
    @Positive(message = "PortId cannot be negative.")
    private Long portId;

 */
}
