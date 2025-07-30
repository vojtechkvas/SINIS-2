package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableEntityCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.net.InetAddress;

@Data
public class IpPoolCreateDto extends RecordableEntityCreateDto {


    @Schema(example = "ethernet")
    @NotBlank(message = "Name cannot be blank.")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String name;

}
