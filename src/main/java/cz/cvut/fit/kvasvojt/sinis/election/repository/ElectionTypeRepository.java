package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.election.domain.ElectionType;
import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ElectionTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ElectionTypeRepository extends JpaRepository<ElectionType, Long> {

    Optional<ElectionType> findByType(ElectionTypeEnum typeEnum);
}
