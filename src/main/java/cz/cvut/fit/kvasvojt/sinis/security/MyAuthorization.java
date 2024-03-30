package cz.cvut.fit.kvasvojt.sinis.security;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.CreatedAndMemberCreateDto;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class MyAuthorization {


    public boolean isGodAdminOrOwner(Authentication authentication, Long idMember) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_GOD_ADMIN.toString())) ||
                (Objects.equals(idMember, ((Member) authentication.getPrincipal()).getIdMember()));
    }

    public boolean isGodAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_GOD_ADMIN.toString()));
    }

    public boolean isChairMan(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_CHAIR_MAN.toString()));
    }

    public boolean isRegistrar(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_REGISTRAR.toString()));
    }

    public boolean isRegistrarOrOwner(Authentication authentication, Long idMember) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_REGISTRAR.toString())) ||
                (Objects.equals(idMember, ((Member) authentication.getPrincipal()).getIdMember()));
    }


    public boolean isRegistrarOrOwner(Authentication authentication, CreatedAndMemberCreateDto createdAndMemberCreateDto) {

        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_REGISTRAR.toString())) ||
                (Objects.equals(createdAndMemberCreateDto.getIdMember(), ((Member) authentication.getPrincipal()).getIdMember()));
    }

    public boolean isNetAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_NET_ADMIN.toString()));
    }

    public boolean isNetAdminOrOwner(Authentication authentication, Long idMember) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_NET_ADMIN.toString())) ||
                (Objects.equals(idMember, ((Member) authentication.getPrincipal()).getIdMember()));
    }

    public boolean isNetAdminOrAccountant(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_NET_ADMIN.toString()) ||
                        authority.getAuthority().equals(RoleTypeEnum.ROLE_ACCOUNTANT.toString()));
    }


    public boolean isStuffAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_STUFF_ADMIN.toString()));
    }

    public boolean isStuffAdminOrOwner(Authentication authentication, Long idMember) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_STUFF_ADMIN.toString())) ||
                (Objects.equals(idMember, ((Member) authentication.getPrincipal()).getIdMember()));
    }

    public boolean isGymAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_GYM_ADMIN.toString()));
    }

    public boolean isGymAdminOrOwner(Authentication authentication, Long idMember) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_GYM_ADMIN.toString())) ||
                (Objects.equals(idMember, ((Member) authentication.getPrincipal()).getIdMember()));
    }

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


