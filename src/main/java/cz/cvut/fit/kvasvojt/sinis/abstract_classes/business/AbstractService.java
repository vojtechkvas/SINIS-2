package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.EntityAlreadyCreatedException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.Identifiable;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.metamodel.EntityType;
import org.springframework.core.ResolvableType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
public abstract class AbstractService<T extends Identifiable> {


    @PersistenceContext
    protected EntityManager entityManager;


    protected final Class<T> entityClass;

    @SuppressWarnings("unchecked")
    protected AbstractService() {
        this.entityClass = (Class<T>) ResolvableType.forClass(getClass()).getSuperType().resolveGeneric(0);
    }

    protected EntityType<T> getEntityType() {
        return entityManager.getMetamodel().entity(entityClass);
    }

    public T create(T e) {

        if (e.getId() != null && getRepository().existsById(e.getId())) {
            throw new EntityAlreadyCreatedException();
        }

        e = getRepository().save(e);

        return e;
    }

    @Transactional
    public Iterable<T> createAll(Iterable<T> entities) {
        Iterable<T> createdEntities = Collections.emptyList();

        for (T entity : entities) {
            this.create(entity);
        }
        return createdEntities;
    }


    public T getEntityById(Long id) {
        return getRepository().findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Entity with id = " + id + " not found."));
    }


    public Iterable<T> getAll() {
        return getRepository().findAll();
    }

/*

    public Page<T> getAll(Pageable pageable) {
        return getRepository().findAll(pageable);
    }

    */

    public T update(T e) {
        return getRepository().save(e);
    }

    protected abstract JpaRepository<T, Long> getRepository();

    public void delete(T e) {
        getRepository().delete(e);
    }
}
