package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableEntityCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.net.InetAddress;

@Data
public class StaticIpAddressUpdateDto extends RecordableEntityCreateDto {



    @NotNull(message = "isAssignable must implemented.")
    @Schema(example = "True")
    private boolean isAssignable;

}
