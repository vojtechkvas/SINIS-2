package cz.cvut.fit.kvasvojt.sinis.abstractClasses.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.EntityAlreadyCreatedException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.MyEntityNotFoundException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.EntityWithId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public abstract class AbstractService<T extends EntityWithId> {


    public T create(T e) {

        if (e.getId() != null && getRepository().existsById(e.getId())) {
            throw new EntityAlreadyCreatedException();
        }

        e = getRepository().save(e);

        return e;
    }

    @Transactional
    public Iterable<T> createAll(Iterable<T> entities) {
        List<T> createdEntities = new ArrayList<>();
        for (T entity : entities) {
            this.create(entity);
        }
        return createdEntities;
    }


    public T getEntityById(Long id) {
        return getRepository().findById(id)
                .orElseThrow(() -> new MyEntityNotFoundException("Entity with id = " + id + " not found."));
    }


    public Iterable<T> getAll() {
        return getRepository().findAll();
    }

    public T update(T e) {
        return getRepository().save(e);
    }

    protected abstract JpaRepository<T, Long> getRepository();

    public void delete(T e) {
        getRepository().delete(e);
    }
}
