package cz.cvut.fit.kvasvojt.sinis.printer.repository;

import cz.cvut.fit.kvasvojt.sinis.printer.domain.ResourceUse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResourceUseRepository extends JpaRepository<ResourceUse, Long> {

}
