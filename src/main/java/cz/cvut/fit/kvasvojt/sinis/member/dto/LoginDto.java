package cz.cvut.fit.kvasvojt.sinis.member.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data

public class LoginDto {

    @Schema(defaultValue = "Naftenko_Petrolijevic@hotmail.com")
    @NotBlank(message = "Username cannot be blank")
    private String username;

    @Schema(defaultValue = "Aa123456")
    @NotBlank(message = "Password cannot be blank")
    private String password;

}
