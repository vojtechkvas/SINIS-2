package cz.cvut.fit.kvasvojt.sinis.modules.printer.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.ResourceUse;
import org.springframework.stereotype.Repository;

@Repository
public interface ResourceUseRepository extends IdJpaRepository<ResourceUse, Long> {

}
