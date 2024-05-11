package cz.cvut.fit.kvasvojt.sinis.modules.printer.repository;

import cz.cvut.fit.kvasvojt.sinis.modules.printer.domain.ResourceUse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResourceUseRepository extends JpaRepository<ResourceUse, Long> {

}
