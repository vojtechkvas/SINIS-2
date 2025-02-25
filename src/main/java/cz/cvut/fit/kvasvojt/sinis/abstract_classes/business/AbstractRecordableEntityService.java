package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableEntity;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableEntityJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public abstract class AbstractRecordableEntityService<T extends RecordableEntity> extends AbstractService<T> {


    @Override
    protected abstract RecordableEntityJpaRepository<T, Long> getRepository();


    public Page<T> getAll(Pageable pageable) {
        return getRepository().findAll(pageable);
    }


}
