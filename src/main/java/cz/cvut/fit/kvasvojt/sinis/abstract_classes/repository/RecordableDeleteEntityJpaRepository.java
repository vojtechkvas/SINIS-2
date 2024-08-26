package cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;
import java.util.Optional;

@NoRepositoryBean
public interface RecordableDeleteEntityJpaRepository<T extends RecordableDeleteEntity, I extends Serializable> extends JpaRepository<T, I> {

    Iterable<T> findByDeletedAtIsNotNull();

    Iterable<T> findByDeletedAtIsNull();

    Optional<T> findByIdAndDeletedAtIsNull(I id);
}
