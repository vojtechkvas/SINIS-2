package cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.RecordableMember;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;
import java.util.Optional;

@NoRepositoryBean
public interface RecordableDeleteEntityJpaRepository<T extends RecordableDeleteEntity, ID extends Serializable> extends JpaRepository<T, ID> {

    Iterable<T> findByDeletedAtIsNotNull();

    Iterable<T> findByDeletedAtIsNull();

    Optional<T> findByIdAndDeletedAtIsNull(ID id);
}
