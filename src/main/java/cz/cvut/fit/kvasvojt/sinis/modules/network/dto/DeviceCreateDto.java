package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.enums.DeviceTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class DeviceCreateDto extends MemberCreateDto {


    @Schema(example = "{{$randomMACAddress}}")
    @NotBlank(message = "MAC address cannot be blank.")
    @Pattern(regexp = "^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$",
            message = "Invalid MAC address format.")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String macAddress;

    @Schema(example = "NOTEBOOK")
    @NotNull(message = "Device type cannot be blank.")
    private DeviceTypeEnum type;

    @Schema(example = "{{$randomDomainName}}")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String dns;

    @Schema(example = "My HP")
    @NotBlank(message = "Description cannot be blank.")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String description;

    @Schema(example = "true")
    @NotNull(message = "Is enable IPv6 cannot be blank.")
    private boolean isEnableIpv6;

}
