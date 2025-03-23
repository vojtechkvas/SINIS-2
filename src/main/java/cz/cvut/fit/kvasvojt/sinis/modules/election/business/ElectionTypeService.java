package cz.cvut.fit.kvasvojt.sinis.modules.election.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.ElectionType;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.enums.ElectionTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.election.repository.ElectionTypeRepository;
import org.springframework.stereotype.Service;

@Service
public class ElectionTypeService extends AbstractService<ElectionType> {
    private final ElectionTypeRepository electionTypeRepository;

    public ElectionTypeService(ElectionTypeRepository electionTypeRepository) {
        this.electionTypeRepository = electionTypeRepository;
    }

    @Override
    protected IdJpaRepository<ElectionType, Long> getRepository() {
        return this.electionTypeRepository;
    }

    public ElectionType getByType(ElectionTypeEnum typeEnum) {
        return electionTypeRepository.findByType(typeEnum)
                .orElseThrow(() -> new MyEntityNotFoundException("Election type not found: " + typeEnum));
    }
}
