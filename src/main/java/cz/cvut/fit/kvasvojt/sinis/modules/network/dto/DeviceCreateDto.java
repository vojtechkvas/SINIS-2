package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.network.domain.enums.DeviceTypeEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;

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

    @Schema(example = "{{$randomIPV6}}")
    private InetAddress ipv6Address;

    @Schema(example = "147.32.110.{{randomIPInteger}}")
    private InetAddress ipAddress;


    @Schema(hidden = true)
    @AssertTrue(message = "IPv4 address must be valid.")
    public boolean isIPv4Valid() {
        if (ipAddress == null) {
            return true;
        }
        return ipAddress instanceof Inet4Address;
    }


    @Schema(hidden = true)
    @AssertTrue(message = "IPv6 address must be valid.")
    public boolean isIPv6Valid() {
        if (ipv6Address == null) {
            return true;
        }
        return ipv6Address instanceof Inet6Address;
    }


    @Schema(hidden = true)
    @AssertTrue(message = "IPv6 cannot be set to false if isEnableIpv6 is false.")
    public boolean isEnableIpv6CorrespondToIPv6() {
        if (ipv6Address != null) {
            return isEnableIpv6;
        }
        return true;
    }

}
