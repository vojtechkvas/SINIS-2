package cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;
import java.util.Optional;

@NoRepositoryBean
public interface RecordableDeleteEntityJpaRepository<T extends RecordableDeleteEntity, I extends Serializable> extends RecordableEntityJpaRepository<T, I> {

    Page<T> findByDeletedAtIsNotNull(Pageable pageable);

    Page<T> findByDeletedAtIsNull(Pageable pageable);

    Optional<T> findByIdAndDeletedAtIsNull(I id);
}
