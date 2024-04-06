package cz.cvut.fit.kvasvojt.sinis.payment.dto;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentMappingTypeEnum;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentMappingCreateDto extends RecordableEntityCreateDto {


    @NotNull(message = "idMember cannot be blank.")
    private Long idMember;

    @NotNull(message = "idSemester cannot be blank.")
    private Long idSemester;

    @NotNull(message = "idPayment cannot be blank.")
    private Long idPayment;

    @NotNull(message = "mappedTo cannot be blank.")
    private PaymentMappingTypeEnum mappedTo;

    private List<MembershipTypeEnum> membershipTypeList;

    @AssertTrue(message = "If type is equal to MEMBERSHIP than membershipType cannot be empty.")
    public boolean isValidMembershipTypeList() {

        if (mappedTo == PaymentMappingTypeEnum.MEMBERSHIP) {
            return membershipTypeList != null && !membershipTypeList.isEmpty();
        }
        return true;
    }
}
