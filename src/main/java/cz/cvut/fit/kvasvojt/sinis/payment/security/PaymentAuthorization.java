package cz.cvut.fit.kvasvojt.sinis.payment.security;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class PaymentAuthorization {

    public boolean isAccountant(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_ACCOUNTANT.toString()));
    }

    public boolean isAccountantOrOwner(Authentication authentication, Long idMember) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_ACCOUNTANT.toString())) ||
                (Objects.equals(idMember, ((Member) authentication.getPrincipal()).getIdMember()));
    }
}
