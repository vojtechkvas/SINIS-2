package cz.cvut.fit.kvasvojt.sinis.network.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.enums.DeviceTypeEnum;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class DeviceCreateDto extends MemberCreateDto {


    @Schema(defaultValue = "{{$randomMACAddress}}")
    @NotBlank(message = "MAC address cannot be blank.")
    @Pattern(regexp = "^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$",
            message = "Invalid MAC address format.")
    private String macAddress;

    @Schema(defaultValue = "NOTEBOOK")
    @NotNull(message = "Device type cannot be blank.")
    private DeviceTypeEnum type;

    @Schema(defaultValue = "2023-08-15T18:36:06")
    private LocalDateTime entryAt;

    @Schema(defaultValue = "{{$randomIPV6}}")
    private InetAddress ipv6;

    @Schema(defaultValue = "{{$randomDomainName}}")
    private String dns;

    @Schema(defaultValue = "My HP")
    @NotBlank(message = "Description cannot be blank.")
    private String description;

    @Schema(defaultValue = "false")
    @NotNull(message = "Is enable IPv6 cannot be blank.")
    private boolean isEnableIpv6;

    @Schema(defaultValue = "{{$randomIPV4}}")
    private InetAddress ipv4;

    @Hidden
    @AssertTrue(message = "IPv4 address must be valid.")
    public boolean isIPv4Valid() {
        if (ipv4 == null) {
            return true;
        }
        return ipv4 instanceof Inet4Address;
    }

    @Hidden
    @AssertTrue(message = "IPv6 address must be valid.")
    public boolean isIPv6Valid() {
        if (ipv6 == null) {
            return true;
        }
        return ipv6 instanceof Inet6Address;
    }

    @Hidden
    @AssertTrue(message = "IPv6 cannot be set if isEnableIpv6 is false.")
    public boolean isEnableIpv6CorrespondToIPv6() {
        if (ipv6 != null) {
            return isEnableIpv6;
        }
        return true;
    }

}
