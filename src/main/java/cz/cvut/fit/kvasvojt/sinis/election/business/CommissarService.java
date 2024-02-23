package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.domain.Commissar;
import cz.cvut.fit.kvasvojt.sinis.election.repository.CommissarRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyAssignedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.MyInterfaceDeleteJpaRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class CommissarService extends AbstractDeleteService<Commissar> {
    private final CommissarRepository commissarRepository;

    public CommissarService(CommissarRepository commissarRepository) {
        this.commissarRepository = commissarRepository;
    }

    @Override
    protected MyInterfaceDeleteJpaRepository<Commissar, Long> getRepository() {
        return this.commissarRepository;
    }


    public Iterable<Commissar> readByMemberId(Long memberId, Boolean isDeletionRequested) {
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

        if (commissarRepository.existsByMemberIdAndElectionId(e.getMember().getIdMember(), e.getElection().getIdElection())) {
            throw new EntityAlreadyAssignedException("Member is already commissar in this election.");
        }

        return super.create(e);
    }
}
