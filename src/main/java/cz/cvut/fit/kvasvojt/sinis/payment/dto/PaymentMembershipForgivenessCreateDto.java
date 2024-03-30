package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentMembershipForgivenessCreateDto extends CreatedCreateDto {

    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;

    @NotNull(message = "idSemester cannot be blank.")
    private Long idSemester;

    @NotNull(message = "membershipType cannot be blank.")
    private MembershipTypeEnum membershipType;

}
