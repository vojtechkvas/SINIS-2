package cz.cvut.fit.kvasvojt.sinis.payment.controller.dto;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.controller.dto.CreatedPostDto;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.PaymentMappingTypeEnum;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentMappingPostDto extends CreatedPostDto {

    @NotBlank(message = "Type cannot be blank.")
    private PaymentMappingTypeEnum type;
    private List<MembershipTypeEnum> membershipType;

    @AssertTrue(message = "If type is equal to MEMBERSHIP than membershipType cannot be empty.")
    public boolean isStartOfMappingPaymentBeforeEndOfMappingPayment() {
        if (type == PaymentMappingTypeEnum. MEMBERSHIP){
            return !membershipType.isEmpty();
        }
        return true;
    }
}
