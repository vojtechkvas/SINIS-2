package cz.cvut.fit.kvasvojt.sinis.modules.email_sinis_alias.dto;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.dto.MemberCreateDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class EmailSinisAliasCreateDto extends MemberCreateDto {


    @Schema(example = "{{$randomLastName}}{{randomChars}}@sin.cvut.cz")
    @NotBlank(message = "Email cannot be blank.")
    @Email(message = "Email has to have a valid format.")
    @Size(max = 256, message = "'${validatedValue}' cannot exceed {max} characters.")
    private String email;

    @Schema(hidden = true)
    @AssertTrue(message = "Check if email has valid domain name [@sin.cvut.cz].")
    public boolean isValidDomainName() {
        return email.endsWith("@sin.cvut.cz");
    }
}
