package cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;

@NoRepositoryBean
public interface RecordableEntityJpaRepository<T extends RecordableEntity, I extends Serializable> extends IdJpaRepository<T, I>, JpaSpecificationExecutor<T> {


}
