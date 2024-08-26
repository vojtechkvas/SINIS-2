package cz.cvut.fit.kvasvojt.sinis.modules.election.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractMemberService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Commissar;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.modules.election.repository.CandidateRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.election.repository.CommissarRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import org.springframework.stereotype.Service;

@Service
public class CommissarService extends AbstractMemberService<Commissar> {
    private final CommissarRepository commissarRepository;
    private final CandidateRepository candidateRepository;

    public CommissarService(CommissarRepository commissarRepository, CandidateRepository candidateRepository) {
        this.commissarRepository = commissarRepository;
        this.candidateRepository = candidateRepository;
    }

    @Override
    protected MemberRecordJpaRepository<Commissar, Long> getRepository() {
        return this.commissarRepository;
    }

    public Iterable<Commissar> getByElectionsId(Long electionsId, boolean isNotDeleted) {
        if (isNotDeleted) {
            return commissarRepository.findByElectionIdAndDeletedAtIsNull(electionsId);
        } else {
            return commissarRepository.findByElectionId(electionsId);
        }
    }

    @Override
    public Commissar create(Commissar e) {

        if (existsValid(e.getElection(), e.getMember())) {
            throw new EntityAlreadyAssignedException("Member is already commissar in this election.");
        }

        if (candidateRepository.existsValid(e.getElection(), e.getMember())) {
            throw new EntityAlreadyAssignedException("Member is already candidate in this election.");
        }

        return super.create(e);
    }

    public boolean existsValid(Election election, Member member) {
        return commissarRepository.existsValid(election, member);
    }

    public boolean isCommissar(Election election, Member member) {
        return commissarRepository.existsCommissar(election, member);
    }
}
