package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.net.Inet4Address;
import java.net.InetAddress;

@Data
public class IPAddressPostDto {

    private InetAddress ipv4;

    @AssertTrue(message = "IPv4 address must be valid.")
    public boolean isIPv4Valid() {
        if (ipv4 == null) {
            return true;
        }
        return ipv4 instanceof Inet4Address;
    }
}
