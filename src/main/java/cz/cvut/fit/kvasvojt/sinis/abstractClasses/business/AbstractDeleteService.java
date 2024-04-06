package cz.cvut.fit.kvasvojt.sinis.abstractClasses.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;

public abstract class AbstractDeleteService<T extends RecordableDeleteEntity> extends AbstractService<T> {


    public T delete(Member login, String comment, T entity) {

        if (entity.isDeleted()) {
            throw new EntityAlreadyDeletedException();
        }

        entity.delete(login, comment);
        entity = getRepository().save(entity);
        return entity;
    }


    public T getNotDeletedEntityById(Long id) {
        return getRepository().findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new MyEntityNotFoundException("Entity with id = " + id + " not found, because does not exist or was deleted."));
    }


    public Iterable<T> getByDeletedAtIsNotNull() {
        return getRepository().findByDeletedAtIsNotNull();
    }

    public Iterable<T> getAll(Boolean isNotDeleted) {
        if (isNotDeleted) {
            return getRepository().findByDeletedAtIsNull();
        } else {
            return getRepository().findAll();
        }
    }


    @Override
    protected abstract RecordableDeleteEntityJpaRepository<T, Long> getRepository();


}
