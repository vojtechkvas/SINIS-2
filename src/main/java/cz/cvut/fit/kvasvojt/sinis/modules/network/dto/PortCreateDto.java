package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableEntityCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class PortCreateDto extends RecordableEntityCreateDto {

    @Schema(example = "1")
    @Positive(message = "idSocket cannot be negative.")
    @NotNull(message = "idSocket cannot be blank.")
    private Long idSocket;


    @Schema(example = "1")
    @Positive(message = "idSwitch cannot be negative.")
    @NotNull(message = "idSwitch cannot be blank.")
    private Long idSwitch;


    @Schema(example = "{{$randomDomainName}}")
    @NotBlank(message = "Name cannot be blank.")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String name;

}
