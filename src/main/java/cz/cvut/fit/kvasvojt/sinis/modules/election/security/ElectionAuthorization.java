package cz.cvut.fit.kvasvojt.sinis.modules.election.security;

import cz.cvut.fit.kvasvojt.sinis.modules.election.business.CommissarService;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.security.MyAuthorization;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
public class ElectionAuthorization extends MyAuthorization {


    private final CommissarService commissarService;

    public ElectionAuthorization(CommissarService commissarService) {
        this.commissarService = commissarService;
    }

    public boolean isCommissar(Authentication authentication, Election election) {

        Member loginMember = ((Member) authentication.getPrincipal());
        return commissarService.isCommissar(election, loginMember) || isGodAdmin(authentication);
    }

    public boolean isCommissarOrChairMan(Authentication authentication, Election election) {
        Member loginMember = ((Member) authentication.getPrincipal());
        return commissarService.isCommissar(election, loginMember) || isGodAdmin(authentication);
    }
}
