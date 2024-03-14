package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedAndMemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.enums.DeviceTypeEnum;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;

@EqualsAndHashCode(callSuper = true)
@Data
public class DeviceCreateDto extends CreatedAndMemberCreateDto {


    @NotBlank(message = "MAC address cannot be blank.")
    @Pattern(regexp = "^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$",
            message = "Invalid MAC address format.")
    private String macAddress;

    @NotNull(message = "MAC address cannot be blank.")
    private DeviceTypeEnum type;


    private InetAddress ipv6;

    private InetAddress dns;

    @NotBlank(message = "Description cannot be blank.")
    private String description;

    @NotNull(message = "Is enable IPv6 cannot be blank.")
    private boolean isEnableIpv6;


    private InetAddress ipv4;


    @AssertTrue(message = "IPv4 address must be valid.")
    public boolean isIPv4Valid() {
        if (ipv4 == null) {
            return true;
        }
        return ipv4 instanceof Inet4Address;
    }

    @AssertTrue(message = "IPv6 address must be valid.")
    public boolean isIPv6Valid() {
        if (ipv6 == null) {
            return true;
        }
        return ipv6 instanceof Inet6Address;
    }

    @AssertTrue(message = "Invalid format. Should be a valid DNS, IPv4, IPv6 address, or empty.")
    public boolean isDNSValid() {
        if (dns == null) {
            return true;
        }
        return dns instanceof Inet6Address || dns instanceof Inet4Address;
    }
}
