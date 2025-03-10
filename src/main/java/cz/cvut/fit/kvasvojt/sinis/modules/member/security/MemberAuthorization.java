package cz.cvut.fit.kvasvojt.sinis.modules.member.security;

import cz.cvut.fit.kvasvojt.sinis.modules.member.business.RoleAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Role;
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

import java.util.List;
import java.util.Objects;

@Component
public class MemberAuthorization extends MyAuthorization {


    private final RoleAssignmentService roleAssignmentService;

    public MemberAuthorization(RoleAssignmentService roleAssignmentService) {
        super();
        this.roleAssignmentService = roleAssignmentService;
    }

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

    public boolean hasRole(List<Role> roles, RoleTypeEnum roleTypeEnum) {

        return roles.parallelStream()
                .anyMatch(role -> role.getType().equals(roleTypeEnum));
    }

    public boolean isRegistrarOfRole(Authentication authentication, RoleTypeEnum role) {

        Member loginMember = ((Member) authentication.getPrincipal());

        List<Role> roles = roleAssignmentService.getValidRolesForMemberByActiveEmail(
                loginMember.getActiveEmail(),
                BlockAccessTypeEnum.NETWORK_ACCESS,
                BlockAccessTypeEnum.GYM_ACCESS
        );
        System.out.print("roles SS ");
        System.out.print(roles);
        if (hasRole(roles, RoleTypeEnum.ROLE_GOD_ADMIN)) {
            return true;
        }


        if (hasRole(roles, RoleTypeEnum.ROLE_HEAD_OF_GYM_ADMINS) && role == RoleTypeEnum.ROLE_GYM_ADMIN) {
            return true;
        }

        if (hasRole(roles, RoleTypeEnum.ROLE_HEAD_OF_NET_ADMINS) && (role == RoleTypeEnum.ROLE_NET_ADMIN
                || role == RoleTypeEnum.ROLE_REGISTRAR)) {
            return true;
        }

        return
                (hasRole(roles, RoleTypeEnum.ROLE_CHAIR_MAN)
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

        List<Role> roles = roleAssignmentService.getValidRolesForMemberByActiveEmail(
                loginMember.getActiveEmail(),
                BlockAccessTypeEnum.NETWORK_ACCESS,
                BlockAccessTypeEnum.GYM_ACCESS
        );

        if (hasRole(roles, RoleTypeEnum.ROLE_NET_ADMIN) && blockAccessCreateDto.getBlockAccessType() == BlockAccessTypeEnum.NETWORK_ACCESS) {
            return true;
        }

        return (hasRole(roles, RoleTypeEnum.ROLE_GYM_ADMIN) && blockAccessCreateDto.getBlockAccessType() == BlockAccessTypeEnum.GYM_ACCESS);
    }
}
