package cz.cvut.fit.kvasvojt.sinis.membership.security;

import cz.cvut.fit.kvasvojt.sinis.membership.repository.MemberRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final MemberRepository userRepository;



    public CustomUserDetailsService(MemberRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByActiveMailAndDateAgreementEndsIsNullAndDeletionRequestAtIsNullAndDeletionRequestByIsNull(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
    }
}
