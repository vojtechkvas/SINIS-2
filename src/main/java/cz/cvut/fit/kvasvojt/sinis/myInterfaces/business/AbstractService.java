package cz.cvut.fit.kvasvojt.sinis.myInterfaces.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.EntityWithId;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public abstract class AbstractService<T extends EntityWithId> {

/*
    protected final CrudRepository<T, Long> repository;
    AbstractService(   CrudRepository<T, Long> repository ){
this. repository = repository;
    }*/

    public T create(T e) {
        if (e.getId() != null && getRepository().existsById(e.getId())) {
            throw new IllegalArgumentException("Cannot create already created entity.");
        }
        try {
            e = getRepository().save(e);
        } catch (DataIntegrityViolationException e2) {
            throw new IllegalArgumentException(e2.getMessage());
        }
        return e;
    }


    public Optional<T> getById(Long id) {
        return getRepository().findById(id);
    }

    public Iterable<T> getAll() {
        return getRepository().findAll();
    }

    public T update(T e) {
        return getRepository().save(e);
    }

    protected abstract CrudRepository<T, Long> getRepository();

    public void delete(T e) {
        getRepository().delete(e);
    }
}
