package cz.cvut.fit.kvasvojt.sinis.network.controller.dto;

import jakarta.validation.constraints.AssertTrue;
import lombok.Data;

import java.net.Inet4Address;
import java.net.InetAddress;

@Data
public class IPAddressCreateDto {

    private InetAddress ipv4;

    @AssertTrue(message = "IPv4 address must be valid.")
    public boolean isIPv4Valid() {
        if (ipv4 == null) {
            return true;
        }
        return ipv4 instanceof Inet4Address;
    }
}
