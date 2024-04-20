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
public class PortCreateDto extends RecordableEntityCreateDto {

    @Schema(defaultValue = "{{idSocket}}")
    @Positive(message = "idSocket cannot be negative.")
    @NotNull(message = "idSocket cannot be blank.")
    private Long idSocket;


    @Schema(defaultValue = "{{idSwitch}}")
    @Positive(message = "idSwitch cannot be negative.")
    @NotNull(message = "idSwitch cannot be blank.")
    private Long idSwitch;


    @Schema(defaultValue = "{{$randomDomainName}}")
    @NotBlank(message = "Name cannot be blank.")
    private String name;

}
