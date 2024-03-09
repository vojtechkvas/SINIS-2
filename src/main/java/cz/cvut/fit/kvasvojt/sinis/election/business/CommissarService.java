package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Commissar;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.election.repository.CandidateRepository;
import cz.cvut.fit.kvasvojt.sinis.election.repository.CommissarRepository;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.stereotype.Service;

@Service
public class CommissarService extends AbstractDeleteService<Commissar> {
    private final CommissarRepository commissarRepository;
    private final CandidateRepository candidateRepository;

    public CommissarService(CommissarRepository commissarRepository, CandidateRepository candidateRepository) {
        this.commissarRepository = commissarRepository;
        this.candidateRepository = candidateRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<Commissar, Long> getRepository() {
        return this.commissarRepository;
    }


    public Iterable<Commissar> getByMemberId(Long memberId, Boolean isDeletionRequested) {
        if (isDeletionRequested) {
            return commissarRepository.findByMemberIdDeleted(memberId);
        } else {
            return commissarRepository.findByMemberIdNotDeleted(memberId);
        }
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
}
