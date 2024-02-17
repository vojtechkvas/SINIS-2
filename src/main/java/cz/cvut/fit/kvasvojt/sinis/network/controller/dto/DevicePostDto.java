package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import cz.cvut.fit.kvasvojt.sinis.network.domain.enums.DeviceTypeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class DevicePostDto extends CreatedPostDto {


    @NotBlank(message = "MAC address cannot be blank.")
    @Pattern(regexp = "^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$",
            message = "Invalid MAC address format.")
    private String macAddress;

    @NotNull(message = "MAC address cannot be blank.")
    private DeviceTypeEnum type;

    @Pattern(regexp = "^([a-fA-F0-9]{1,4}:){7}[a-fA-F0-9]{1,4}$", message = "Invalid IPv6 format.")

    @NotBlank(message = "IPv6 address cannot be blank.")
    private String ipv6;

    @Pattern(regexp = "^$|^(([a-zA-Z0-9]|[a-zA-Z0-9][a-zA-Z0-9\\-]*[a-zA-Z0-9])\\.)*([A-Za-z0-9]|[A-Za-z0-9][A-Za-z0-9\\-]*[A-Za-z0-9])$|^(([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])\\.){3}([0-9]|[1-9][0-9]|1[0-9]{2}|2[0-4][0-9]|25[0-5])$|^([0-9a-fA-F]{1,4}:){7}([0-9a-fA-F]{1,4}|:)$",
            message = "Invalid format. Should be a valid DNS, IPv4, IPv6 address, or empty.")
    private String dns;

    @NotBlank(message = "Description cannot be blank.")
    private String description;

    @NotNull(message = "Is enable IPv6 cannot be blank.")
    private boolean isEnableIpv6;


    @NotBlank(message = "IPv4 address cannot be blank.")
    @Pattern(regexp = "^([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\." +
            "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\." +
            "([01]?\\d\\d?|2[0-4]\\d|25[0-5])\\." +
            "([01]?\\d\\d?|2[0-4]\\d|25[0-5])$",
            message = "Invalid IPv4 format.")
    private String ipv4;
}
