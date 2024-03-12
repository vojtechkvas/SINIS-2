package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.repository.MemberRepository;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@EnableScheduling
public class MemberCleanupScheduler {
    private final MemberService memberService;
    private final MemberRepository memberRepository;

    public MemberCleanupScheduler(MemberService memberService, MemberRepository memberRepository) {
        this.memberService = memberService;
        this.memberRepository = memberRepository;
    }

 //   @Scheduled(cron = "0 0 0 * * *")
    @Scheduled(cron = "0 * * * * *")
    public void processDeleteRequests() {
        System.out.println("processDeleteRequests");
        Iterable<Member> membersToDelete = memberService.getMembersToDelete();
        System.out.println("processDeleteRequests");

        memberRepository.deleteAll(membersToDelete);
    }
}
