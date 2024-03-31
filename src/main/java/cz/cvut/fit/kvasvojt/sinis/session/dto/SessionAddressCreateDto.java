package cz.cvut.fit.kvasvojt.sinis.session.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.time.LocalDateTime;


@Data
public class SessionAddressCreateDto {

    @NotNull(message = "startAt start cannot be blank.")
    private LocalDateTime startAt;

    private LocalDateTime endAt;

    @NotNull(message = "address stop cannot be blank.")
    private InetAddress address;

    @AssertTrue(message = "address must be valid IPv4 or IPv6.")
    public boolean isAddressValid() {
        return address instanceof Inet4Address || address instanceof Inet6Address;
    }

}
