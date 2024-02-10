package cz.cvut.fit.kvasvojt.sinis.membership.business;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.EntityWithId;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public abstract class AbstractService<T extends EntityWithId> {

    public T create(T e) {
        System.out.println("create 55555" + e);

        if (e.getId() != null && getRepository().existsById(e.getId())) {
            throw new IllegalArgumentException("Cannot create already created entity.");
        }
        try {
            e = getRepository().save(e);
        } catch (DataIntegrityViolationException e2) {
            System.out.println("dddd 55555" + e2.getClass() + " " + e2.getMessage());
            throw new IllegalArgumentException(e2.getMessage());
        }
        /*catch (Exception $e2) {

            System.out.println("dddd 55555" + $e2.getClass() + " " + $e2.getMessage());

        }*/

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

    public void deleteById(Long id) {
        getRepository().deleteById(id);
    }

    protected abstract CrudRepository<T, Long> getRepository();
}
