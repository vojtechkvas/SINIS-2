package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PaymentMembershipForgivenessCreateDto extends RecordableEntityCreateDto {

    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;

    @NotNull(message = "idSemester cannot be blank.")
    private Long idSemester;

    @NotNull(message = "membershipType cannot be blank.")
    private MembershipTypeEnum membershipType;

}
