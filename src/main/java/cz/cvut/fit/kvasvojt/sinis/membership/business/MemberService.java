package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.MemberRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class MemberService extends AbstractService<Member> {

    @Autowired
    private MemberRepository memberRepository;


    private final PasswordEncoder passwordEncoder;

    public MemberService(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }
/*
    @Override
    public UserDetails loadUserByUsername(String activeEmail) throws UsernameNotFoundException {
        Member member = memberRepository.findByActiveEmail(activeEmail);
        if (member == null) {
            throw new UsernameNotFoundException("Member not found with email: " + activeEmail);
        }

        return new org.springframework.security.core.userdetails.User(
                member.getFirstName(),
                member.getPassword(),
                new ArrayList<>()
        );
    }
*/


    public boolean existsByActiveEmail(String email) {
        return this.memberRepository.existsByActiveEmail(email);
    }

    public Optional<Member> getByActiveEmail(String email) {
        return this.memberRepository.findValidMemberByActiveEmail(email);
    }

    @Override
    protected JpaRepository<Member, Long> getRepository() {
        return this.memberRepository;
    }


    public List<Member> getAllMembersIdentityCheckAndDeletionCheck(boolean isIdentityCheck, boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return memberRepository.findAllMembersIdentityCheckAndDeleted(isIdentityCheck);
        } else {
            return memberRepository.findAllMembersIdentityCheckAndNotDeleted(isIdentityCheck);

        }
    }

    public Member deleteRequest(Member login, String comment, Member member) {

        if (member.isDeleted()) {
            throw new EntityAlreadyDeletedException();
        }


        LocalDateTime currentDate = LocalDate.now().atStartOfDay();
        LocalDateTime willBeDeleteAt = currentDate.plusYears(1).withMonth(10).withDayOfMonth(1);


        member.deleteRequest(login, comment, willBeDeleteAt);
        member = memberRepository.save(member);

        return member;
    }

    public Member changePassword(String oldPassword, String newPassword, Member updateMember) {

        oldPassword = passwordEncoder.encode(oldPassword);

        if (passwordEncoder.matches(oldPassword, updateMember.getPassword())) {
            throw new IllegalArgumentException("Old password is incorrect.");
        }

        newPassword = passwordEncoder.encode(newPassword);
        updateMember.setPassword(newPassword);
        return updateMember;
    }
}

