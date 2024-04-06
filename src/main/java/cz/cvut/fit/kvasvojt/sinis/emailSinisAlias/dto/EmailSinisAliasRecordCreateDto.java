package cz.cvut.fit.kvasvojt.sinis.emailSinisAlias.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberRecordCreateDto;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class EmailSinisAliasRecordCreateDto extends MemberRecordCreateDto {

    @NotBlank(message = "Email cannot be blank.")
    @Email(message = "Email has to have a valid format.")
    private String email;

    @AssertTrue(message = "Check if email has valid domain name [@sin.cvut.cz].")
    public boolean isValidDomainName() {
        return email.endsWith("@sin.cvut.cz");
    }
}
