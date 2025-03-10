package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.RecordableEntityCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class StaticIpAddressAssociatedCreateDto extends RecordableEntityCreateDto {

    @Schema(example = "2")
    @Positive(message = "idDevice must be a positive integer.")
    @NotNull(message = "idDevice cannot be blank.")
    private Long idDevice;

    @Schema(example = "3")
    // @Positive(message = "idStaticIpAddress must be a positive integer.")
    //  @NotNull(message = "idStaticIpAddress cannot be blank.")
    private Long idStaticIpAddress;

}
