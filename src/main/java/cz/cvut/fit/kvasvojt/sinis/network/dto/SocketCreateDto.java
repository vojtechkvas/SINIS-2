package cz.cvut.fit.kvasvojt.sinis.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class SocketCreateDto extends RecordableEntityCreateDto {

    @Schema(defaultValue = "10")
    @Positive(message = "idRoom cannot be negative.")
    @NotNull(message = "idRoom cannot be blank.")
    private Long idRoom;

    @Schema(defaultValue = "{{$randomDomainName}}")
    @NotBlank(message = "Name cannot be blank.")
    private String name;

}
