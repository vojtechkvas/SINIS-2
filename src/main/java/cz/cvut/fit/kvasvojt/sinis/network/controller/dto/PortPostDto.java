package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PortPostDto extends CreatedPostDto {
    @NotBlank(message = "Name cannot be blank.")
    private String name;

    @Positive(message = "SocketId cannot be negative.")
    private Long SocketId;
}
