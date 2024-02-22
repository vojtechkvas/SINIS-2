package cz.cvut.fit.kvasvojt.sinis.election.repository;

import cz.cvut.fit.kvasvojt.sinis.election.domain.ValidVoters;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ValidVotersRepository extends JpaRepository<ValidVoters, Long> {

}
