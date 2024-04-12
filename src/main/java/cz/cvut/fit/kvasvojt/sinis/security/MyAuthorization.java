package cz.cvut.fit.kvasvojt.sinis.security;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class MyAuthorization {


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

    public boolean isNetAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_NET_ADMIN.toString()));
    }

    public boolean isGymAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_GYM_ADMIN.toString()));
    }

    public boolean isStuffAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_STUFF_ADMIN.toString()));
    }

    public boolean isAccountant(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_ACCOUNTANT.toString()));
    }

    public boolean isOwner(Authentication authentication, Long idMember) {
        return (Objects.equals(idMember, ((Member) authentication.getPrincipal()).getIdMember()));
    }

    public boolean isGodAdminOrOwner(Authentication authentication, Long idMember) {
        return isGodAdmin(authentication) || isOwner(authentication, idMember);

    }

    public boolean isRegistrarOrOwner(Authentication authentication, Long idMember) {
        return isRegistrar(authentication) || isOwner(authentication, idMember);
    }

    public boolean isRegistrarAndNotOwner(Authentication authentication, Long idMember) {
        return isRegistrar(authentication) && !isOwner(authentication, idMember);
    }


    public boolean isRegistrarOrOwner(Authentication authentication, MemberCreateDto memberCreateDto) {
        return isRegistrar(authentication) || isOwner(authentication, memberCreateDto.getIdMember());
    }


    public boolean isNetAdminOrOwner(Authentication authentication, Long idMember) {
        return isNetAdmin(authentication) || isOwner(authentication, idMember);
    }

    public boolean isNetAdminOrAccountant(Authentication authentication) {
    /*    return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_NET_ADMIN.toString()) ||
                        authority.getAuthority().equals(RoleTypeEnum.ROLE_ACCOUNTANT.toString()));
 */

        return isNetAdmin(authentication) || isAccountant(authentication);

    }


    public boolean isStuffAdminOrOwner(Authentication authentication, Long idMember) {
        return isStuffAdmin(authentication) || isOwner(authentication, idMember);
    }


    public boolean isGymAdminOrOwner(Authentication authentication, Long idMember) {
        return isGymAdmin(authentication) || isOwner(authentication, idMember);
    }


    public boolean isAccountantOrOwner(Authentication authentication, Long idMember) {
        return isAccountant(authentication) || isOwner(authentication, idMember);
    }

    public boolean canSeeAllMembersAndTheirMemberships(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_REGISTRAR.toString())
                        || authority.getAuthority().equals(RoleTypeEnum.ROLE_MULTI_MEDIA.toString())
                        || authority.getAuthority().equals(RoleTypeEnum.ROLE_GYM_ADMIN.toString())
                        || authority.getAuthority().equals(RoleTypeEnum.ROLE_CHAIR_MAN.toString())
                        || authority.getAuthority().equals(RoleTypeEnum.ROLE_ACCOUNTANT.toString())
                        || authority.getAuthority().equals(RoleTypeEnum.ROLE_STUFF_ADMIN.toString())
                        || authority.getAuthority().equals(RoleTypeEnum.ROLE_STUFF_ADMIN.toString())
                );
    }

    public boolean canSeeAllMembersAndTheirMembershipsOrIsOwner(Authentication authentication, Long idMember) {
        return isOwner(authentication, idMember) || canSeeAllMembersAndTheirMemberships(authentication);
    }

}


