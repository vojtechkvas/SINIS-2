package cz.cvut.fit.kvasvojt.sinis.modules.member.security;

import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.BlockAccessTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.BlockAccessCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.ChangePasswordPatchDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.member.dto.MemberUpdateDto;
import cz.cvut.fit.kvasvojt.sinis.security.MyAuthorization;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

import java.util.Objects;

@Component
public class MemberAuthorization extends MyAuthorization {


    public boolean createMember(Authentication authentication, MemberCreateDto memberCreateDto) {

        if (memberCreateDto.isIdentityCheck()) {
            return true;
        }

        return authentication.getAuthorities().stream()
                .anyMatch(authority -> authority.getAuthority().equals(RoleTypeEnum.ROLE_REGISTRAR.toString()));
    }

    public boolean changePassword(Authentication authentication, ChangePasswordPatchDto changePasswordPatchDto) {

        if (changePasswordPatchDto.getOldPassword() == null) {
            return isGodAdmin(authentication);
        }
        return isGodAdminOrOwner(authentication, changePasswordPatchDto.getIdMember());
    }

    public boolean updateMember(Authentication authentication, MemberUpdateDto memberUpdateDto, Member member) {

        if (!memberUpdateDto.isIdentityCheck() && !member.isIdentityCheck()) {
            return isRegistrarOrOwner(authentication, member.getIdMember());
        }


        if (memberUpdateDto.isIdentityCheck() && !member.isIdentityCheck()) {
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

        if (loginMember.hasRole(RoleTypeEnum.ROLE_GOD_ADMIN)) {
            return true;
        }


        if (loginMember.hasRole(RoleTypeEnum.ROLE_HEAD_OF_GYM_ADMINS) && role == RoleTypeEnum.ROLE_GYM_ADMIN) {
            return true;
        }

        if (loginMember.hasRole(RoleTypeEnum.ROLE_HEAD_OF_NET_ADMINS) && (role == RoleTypeEnum.ROLE_NET_ADMIN
                || role == RoleTypeEnum.ROLE_REGISTRAR)) {
            return true;
        }

        return
                (loginMember.hasRole(RoleTypeEnum.ROLE_CHAIR_MAN)
                        &&
                        (

                                role == RoleTypeEnum.ROLE_HEAD_OF_GYM_ADMINS ||
                                        role == RoleTypeEnum.ROLE_MULTI_MEDIA ||
                                        role == RoleTypeEnum.ROLE_STUFF_ADMIN ||
                                        role == RoleTypeEnum.ROLE_HEAD_OF_NET_ADMINS ||
                                        role == RoleTypeEnum.ROLE_ACCOUNTANT
                        )
                );
    }


    public boolean isRegistrarOfRoleOrOwner(Authentication authentication, RoleAssignment roleAssignment) {

        Member loginMember = ((Member) authentication.getPrincipal());
        if (Objects.equals(roleAssignment.getMember(), loginMember)) {
            return true;
        }

        return isRegistrarOfRole(authentication, roleAssignment.getRole().getType());
    }


    public boolean canBlockAccess(Member loginMember, BlockAccessCreateDto blockAccessCreateDto) {

        if (loginMember.hasRole(RoleTypeEnum.ROLE_NET_ADMIN) && blockAccessCreateDto.getBlockAccessType() == BlockAccessTypeEnum.NETWORK_ACCESS) {
            return true;
        }

        return (loginMember.hasRole(RoleTypeEnum.ROLE_GYM_ADMIN) && blockAccessCreateDto.getBlockAccessType() == BlockAccessTypeEnum.GYM_ACCESS);
    }
}
