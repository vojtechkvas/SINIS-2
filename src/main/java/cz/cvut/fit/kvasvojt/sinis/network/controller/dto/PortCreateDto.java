package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedCreateDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PortCreateDto extends CreatedCreateDto {
    @NotBlank(message = "Name cannot be blank.")
    private String name;

    @Positive(message = "SocketId cannot be negative.")
    private Long SocketId;
}
