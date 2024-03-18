package cz.cvut.fit.kvasvojt.sinis.member.security;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.member.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.dto.MemberPutDto;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.dto.CreatedAndMemberCreateDto;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class MemberAuthorization {


    public boolean canSeeAllMembers(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_NET_ADMIN.toString())
                        || authority.getAuthority().equals(RoleTypeEnum.ROLE_NET_ADMIN.toString())
                        || authority.getAuthority().equals(RoleTypeEnum.ROLE_GYM_ADMIN.toString())
                        || authority.getAuthority().equals(RoleTypeEnum.ROLE_HEAD_OF_NET_ADMINS.toString())
                        || authority.getAuthority().equals(RoleTypeEnum.ROLE_HEAD_OF_GYM_ADMINS.toString())
                        || authority.getAuthority().equals(RoleTypeEnum.ROLE_CHAIR_MAN.toString())
                        || authority.getAuthority().equals(RoleTypeEnum.ROLE_ACCOUNTANT.toString())
                );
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

    public boolean createMember(Authentication authentication, MemberCreateDto memberCreateDto) {

        if (!memberCreateDto.getIdentityCheck()) {
            return true;
        }

        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_REGISTRAR.toString()));
    }

    public boolean updateMember(Authentication authentication, MemberPutDto memberPutDto, Member member) {

        if (!memberPutDto.getIdentityCheck() && !member.getIdentityCheck()) {
            return true;
        }

        if (!memberPutDto.getIdentityCheck()) {
            return authentication.getAuthorities().stream()
                    .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_REGISTRAR.toString())) ||
                    (Objects.equals(member.getIdMember(), ((Member) authentication.getPrincipal()).getIdMember()));
        }


        if (memberPutDto.getIdentityCheck() && !member.getIdentityCheck()) {
            return authentication.getAuthorities().stream()
                    .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_REGISTRAR.toString()));
        }


        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_GOD_ADMIN.toString()));
    }


    public boolean isRegistrarOfRoleOrOwner(Authentication authentication, Long idMember) {

        if (Objects.equals(idMember, ((Member) authentication.getPrincipal()).getIdMember())) {
            return true;
        }

        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_GYM_ADMIN.toString()) ||
                        authority.getAuthority().equals(RoleTypeEnum.ROLE_NET_ADMIN.toString()) ||
                        authority.getAuthority().equals(RoleTypeEnum.ROLE_CHAIR_MAN.toString())
                );
    }


    public boolean isRegistrarOfRole(Authentication authentication, RoleTypeEnum role) {

        Member loginMember = ((Member) authentication.getPrincipal());

        if (loginMember.hasRole(RoleTypeEnum.ROLE_GOD_ADMIN) && role == RoleTypeEnum.ROLE_GOD_ADMIN) {
            return true;
        }


        if (loginMember.hasRole(RoleTypeEnum.ROLE_HEAD_OF_GYM_ADMINS) && role == RoleTypeEnum.ROLE_GYM_ADMIN) {
            return true;
        }

        if (loginMember.hasRole(RoleTypeEnum.ROLE_HEAD_OF_NET_ADMINS) && (role == RoleTypeEnum.ROLE_NET_ADMIN
                || role == RoleTypeEnum.ROLE_REGISTRAR)) {
            return true;
        }

        if (loginMember.hasRole(RoleTypeEnum.ROLE_CHAIR_MAN) &&
                (role == RoleTypeEnum.ROLE_HEAD_OF_GYM_ADMINS
                        || role == RoleTypeEnum.ROLE_MULTI_MEDIA
                        || role == RoleTypeEnum.ROLE_HEAD_OF_NET_ADMINS
                        || role == RoleTypeEnum.ROLE_ACCOUNTANT)) {
            return true;
        }


        return false;
    }


    public boolean isRegistrarOfRoleOrOwner(Authentication authentication, RoleAssignment roleAssignment) {

        Member loginMember = ((Member) authentication.getPrincipal());
        if (Objects.equals(roleAssignment.getMember(), loginMember)) {
            return true;
        }

        return isRegistrarOfRole(authentication, roleAssignment.getRole().getType());
    }


}
