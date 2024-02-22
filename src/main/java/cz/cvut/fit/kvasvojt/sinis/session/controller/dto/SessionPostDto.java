package cz.cvut.fit.kvasvojt.sinis.session.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.time.LocalDateTime;

@Data
public class SessionPostDto extends CreatedPostDto {
    /*
        @NotBlank(message = "Message for block member cannot be blank.")
        private String messageForBlockMember;

        @NotNull(message = "Blocked end cannot be blank.")
        private LocalDateTime blockedEnd;

        */
    @NotNull(message = "Session start cannot be blank.")
    private LocalDateTime sessionStart;

    @NotNull(message = "Session stop cannot be blank.")
    private LocalDateTime sessionStop;

    @Pattern(regexp = "^([0-9A-Fa-f]{2}[:-]){5}([0-9A-Fa-f]{2})$",
            message = "Invalid MAC address format.")
    private String macAddress;

    @Positive(message = "Radius must be positive.")
    private Integer radius;

    private InetAddress ipv4;

    private InetAddress ipv6;

    private String switchName;

    private String postName;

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
}
