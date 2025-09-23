package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableEntityCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.net.InetAddress;

@Data
public class StaticIpAddressCreateDto extends RecordableEntityCreateDto {

    @NotNull(message = "IpAddress must implemented.")
    @Schema(example = "1.32.110.{{randomIPInteger}}")
    private InetAddress ipAddress;

    @NotNull(message = "isAssignable must implemented.")
    @Schema(example = "True")
    private boolean isAssignable;

    @Schema(example = "10")
    @Positive(message = "idIpPool cannot be negative.")
    @NotNull(message = "idIpPool cannot be blank.")
    private Long idIpPool;
}
