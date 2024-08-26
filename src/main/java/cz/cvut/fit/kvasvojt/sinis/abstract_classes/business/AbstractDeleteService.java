package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.EntityNotFoundException;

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
                .orElseThrow(() -> new EntityNotFoundException("Entity with id = " + id + " not found, because does not exist or was deleted."));
    }


    public Iterable<T> getByDeletedAtIsNotNull() {
        return getRepository().findByDeletedAtIsNotNull();
    }

    public Iterable<T> getAll(boolean isNotDeleted) {
        if (isNotDeleted) {
            return getRepository().findByDeletedAtIsNull();
        } else {
            return getRepository().findAll();
        }
    }


    @Override
    protected abstract RecordableDeleteEntityJpaRepository<T, Long> getRepository();


}
