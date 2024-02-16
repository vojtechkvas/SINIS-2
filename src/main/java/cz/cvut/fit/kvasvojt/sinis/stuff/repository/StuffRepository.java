package cz.cvut.fit.kvasvojt.sinis.stuff.repository;

import cz.cvut.fit.kvasvojt.sinis.stuff.domain.Stuff;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.enums.StuffTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface StuffRepository extends JpaRepository<Stuff, Long> {
    Optional<Stuff> findByType(StuffTypeEnum type);

}
