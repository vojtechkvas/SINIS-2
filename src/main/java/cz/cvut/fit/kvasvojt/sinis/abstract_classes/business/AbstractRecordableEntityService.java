package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableEntity;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableEntityJpaRepository;

public abstract class AbstractRecordableEntityService<T extends RecordableEntity> extends AbstractService<T> {


    @Override
    protected abstract RecordableEntityJpaRepository<T, Long> getRepository();


}
