package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.controller.dto.ElectionPostDto;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.repository.ElectionRepository;
import cz.cvut.fit.kvasvojt.sinis.membership.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.membership.business.RoleService;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyAssignedException;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class ElectionService extends AbstractDeleteService<Election> {
    private final ElectionRepository electionRepository;
    private final MemberService memberService;
    private final RoleService roleService;

    public ElectionService(ElectionRepository electionRepository, MemberService memberService, RoleService roleService) {
        this.electionRepository = electionRepository;
        this.memberService = memberService;
        this.roleService = roleService;
    }

    @Override
    protected JpaRepository<Election, Long> getRepository() {
        return this.electionRepository;
    }

    /*
    public Iterable<Election> readByMemberId(Long memberId) {
        return electionRepository.findByMemberId(memberId);
    }
*/

    public Election create(Member loginMember, ElectionPostDto electionPostDto, Member member) {

      /*  Role role = this.roleService.readByType(electionPostDto.getRole()).orElseThrow(
                () -> new EntityNotFoundException(electionPostDto.getRole() + " does not exist in the database.")
        );
        */
        Election election = new Election();
               // (loginMember, electionPostDto.getCreatedComment());

        return create(election);
    }

    @Override
    public Election create(Election e) {
/*
        if (this.electionRepository.existsByMemberIdAndRoleIdAndDeletedAtIsNullAndDeletedByIsNullAndDeletedCommentIsNull(e.getMember().getId(), e.getRole().getId())) {
            throw new EntityAlreadyAssignedException("Member already owns this role.");
        }
*/
        return super.create(e);
    }
}
