package cz.cvut.fit.kvasvojt.sinis.network.security;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class NetworkAuthorization {

    public boolean isNetAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_NET_ADMIN.toString()));
    }

    public boolean isNetAdminOrOwner(Authentication authentication, Long idMember) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_NET_ADMIN.toString())) ||
                (Objects.equals(idMember, ((Member) authentication.getPrincipal()).getIdMember()));
    }
}
