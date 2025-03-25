package cz.cvut.fit.kvasvojt.sinis.security;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.modules.member.business.RoleAssignmentService;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.RoleTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.member.repository.MemberRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.repository.RoleAssignmentRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.MembershipType;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.repository.MembershipRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.repository.MembershipTypeRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.repository.SemesterRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger logger = LoggerFactory.getLogger(CustomUserDetailsService.class);
    private final MemberRepository memberRepository;
    private final RoleAssignmentRepository roleAssignmentRepository;
    private final SemesterRepository semesterRepository;
    private final MembershipRepository membershipRepository;
    private final MembershipTypeRepository membershipTypeRepository;
    private final RoleAssignmentService roleAssignmentService;


    public CustomUserDetailsService(MemberRepository memberRepository, RoleAssignmentRepository roleAssignmentRepository, SemesterRepository semesterRepository, MembershipRepository membershipRepository, MembershipTypeRepository membershipTypeRepository, RoleAssignmentService roleAssignmentService) {
        this.memberRepository = memberRepository;
        this.roleAssignmentRepository = roleAssignmentRepository;
        this.semesterRepository = semesterRepository;
        this.membershipRepository = membershipRepository;
        this.membershipTypeRepository = membershipTypeRepository;
        this.roleAssignmentService = roleAssignmentService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return memberRepository.findValidMemberByActiveEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
    }


    public Collection<? extends GrantedAuthority> getAuthorities(String username) {

        Set<SimpleGrantedAuthority> setSimpleGrantedAuthority = new HashSet<>();

        Optional<Member> memberOptional = memberRepository.findValidMemberByActiveEmail(username);

        if (memberOptional.isEmpty()) {
            logger.info("Member " + username + " by active email not found.");
            return setSimpleGrantedAuthority;
        }
        if (memberOptional.get().isDeleted()) {
            logger.info("Member " + username + " is deleted.");
            return setSimpleGrantedAuthority;
        }

        Optional<Semester> semesterOptional = semesterRepository.findCurrentSemesterForMapping();
        if (semesterOptional.isEmpty()) {
            logger.info("Currently no valid semester so no roles assigned.");
            return setSimpleGrantedAuthority;
        }

        Optional<MembershipType> membershipTypeOptional = membershipTypeRepository.getMembershipTypeByMembershipTypeEnum(MembershipTypeEnum.BASIC_MEMBERSHIP);
        if (membershipTypeOptional.isEmpty()) {
            logger.info("Currently no valid MembershipTypeEnum BASIC_MEMBERSHIP.");
            return setSimpleGrantedAuthority;
        }

        if (!membershipRepository.existsMembership(semesterOptional.get(),
                membershipTypeOptional.get(),
                memberOptional.get())) {
            logger.info("Member " + username + " do not have basic valid membership.");
            return setSimpleGrantedAuthority;
        }

        //  List<Role> roles = roleAssignmentRepository.findValidRolesForMemberByActiveEmail(username, BlockAccessTypeEnum.NETWORK_ACCESS, BlockAccessTypeEnum.GYM_ACCESS);

        List<RoleTypeEnum> roles = roleAssignmentService.getValidRolesForMemberByActiveEmail(username);


        setSimpleGrantedAuthority = roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.getValue()))
                .collect(Collectors.toSet());

        return setSimpleGrantedAuthority;
    }

    public Member getValidEntityByActiveEmail(String email) {
        return memberRepository.findByActiveEmailAndDeletionRequestAtIsNull(email)
                .orElseThrow(() -> new MyEntityNotFoundException("Member with email = " + email + " not found, because does not exist or was deleted."));


    }

}
