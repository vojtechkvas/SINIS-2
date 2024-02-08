package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@EnableScheduling
public class MemberCleanupScheduler {

    @Autowired
    private MemberRepository memberRepository;

    @Scheduled(cron = "0 0 0 * * ?")
    public void processDeleteRequests() {
        List<Member> membersToDelete = memberRepository.findMembersToDelete();

      memberRepository.deleteAll(membersToDelete);

    }
}
