package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.domain.*;
import cz.cvut.fit.kvasvojt.sinis.election.repository.CommissarRepository;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.AbstractDeleteService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class CommissarService extends AbstractDeleteService<Commissar> {
    private final CommissarRepository commissarRepository;

    public CommissarService(CommissarRepository commissarRepository) {
        this.commissarRepository = commissarRepository;
    }

    @Override
    protected JpaRepository<Commissar, Long> getRepository() {
        return this.commissarRepository;
    }


    public Iterable<Commissar> readByMemberId(Long memberId, Boolean isDeletionRequested) {
        if (isDeletionRequested){
            return commissarRepository.findByMemberIdDeleted(memberId);
        }else {
            return commissarRepository.findByMemberIdNotDeleted(memberId);
        }
    }
}
