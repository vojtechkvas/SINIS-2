package cz.cvut.fit.kvasvojt.sinis.membership.security;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Role;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.RoleAssignment;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.MemberRepository;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.RoleAssignmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private MemberRepository userRepository;

    @Autowired
    private RoleAssignmentRepository roleAssignmentRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Member user = userRepository.findByActiveMailAndDateAgreementEndsIsNullAndDeletionRequestAtIsNullAndDeletionRequestByIsNull(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));


        System.out.println("user ff");
        System.out.println(user);

        System.out.println("user ff end ");

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
              getAuthorities( user)
        );
    }


    private Collection<? extends GrantedAuthority> getAuthorities(Member user) {

    List<RoleAssignment>    roleAssignment =   roleAssignmentRepository.findByMemberId(user.getId());

        System.out.println( user.getId()  );
        System.out.println( user  );
        System.out.println( roleAssignment  );

System.out.println( roleAssignment.stream()
        .map(role -> new SimpleGrantedAuthority(role.getRole().getType().getValue()))
        .collect(Collectors.toList())  );

        return roleAssignment.stream()
                .map(role -> new SimpleGrantedAuthority(role.getRole().getType().getValue()))
                .collect(Collectors.toList());


    }
/**/
}
