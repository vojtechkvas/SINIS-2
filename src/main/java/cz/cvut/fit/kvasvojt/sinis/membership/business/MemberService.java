package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class MemberService extends AbstractService<Member> {

    @Autowired
    private MemberRepository memberRepository;
/*
    @Override
    public UserDetails loadUserByUsername(String activeEmail) throws UsernameNotFoundException {
        Member member = memberRepository.findByActiveMail(activeEmail);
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


    public  boolean existsByActiveMail(String email) {
        return this.memberRepository.existsByActiveMail(email);
    }
    public Optional<Member>  getByActiveMail(String email) {
        return this.memberRepository.findByActiveMail(email);
    }


    @Override
    protected JpaRepository<Member, Long> getRepository() {
        return this.memberRepository;
    }


    public Member deleteRequest(Member login, String comment, Member member ){

        if (member.isDeleted()) {
            throw new EntityAlreadyDeletedException();
        }

        member.deleteRequest(login,  comment );
        member = memberRepository.save(member);

        return member;
    }
}
