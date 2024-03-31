package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.election.domain.ElectionType;
import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ElectionTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.election.repository.ElectionTypeRepository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public class ElectionTypeService extends AbstractService<ElectionType> {
    private final ElectionTypeRepository electionTypeRepository;

    public ElectionTypeService(ElectionTypeRepository electionTypeRepository) {
        this.electionTypeRepository = electionTypeRepository;
    }

    @Override
    protected JpaRepository<ElectionType, Long> getRepository() {
        return this.electionTypeRepository;
    }

    public ElectionType getByType(ElectionTypeEnum typeEnum) {
        return electionTypeRepository.findByType(typeEnum)
                .orElseThrow(() -> new MyEntityNotFoundException("Election type not found: " + typeEnum));
    }
}
