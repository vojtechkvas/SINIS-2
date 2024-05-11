package cz.cvut.fit.kvasvojt.sinis.modules.network.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import lombok.Data;

import java.net.Inet4Address;
import java.net.InetAddress;

@Data
public class IPAddressCreateDto {

    @Schema(example = "1.32.110.{{randomIPInteger}}")
    private InetAddress ipv4;


    @Schema(hidden = true)
    @AssertTrue(message = "IPv4 address must be valid.")
    public boolean isIPv4Valid() {
        if (ipv4 == null) {
            return true;
        }
        return ipv4 instanceof Inet4Address;
    }
}
