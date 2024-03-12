package cz.cvut.fit.kvasvojt.sinis.myInterfaces.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedJpaRepository;

public abstract class AbstractDeletedService<T extends CreatedDeleted> extends AbstractService<T> {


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

    public Iterable<T> getAll( Boolean isNotDeleted) {
        if (isNotDeleted) {
            return getRepository().findByDeletedAtIsNull();
        } else {
            return getRepository().findAll();
        }
    }


    @Override
    protected abstract CreatedDeletedJpaRepository<T, Long> getRepository();


}
