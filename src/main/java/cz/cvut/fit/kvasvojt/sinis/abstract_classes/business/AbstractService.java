package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.EntityAlreadyCreatedException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.Identifiable;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.Specification.IdSpecification;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.metamodel.EntityType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ResolvableType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Map;

@Service
public abstract class AbstractService<T extends Identifiable> {

    private static final Logger logger = LoggerFactory.getLogger(AbstractService.class);


    @PersistenceContext
    protected EntityManager entityManager;

    //  protected abstract JpaRepository<T, Long> getRepository();

    protected abstract IdJpaRepository<T, Long> getRepository();

    protected final Class<Identifiable> entityClass;

    @SuppressWarnings("unchecked")
    protected AbstractService() {
        this.entityClass = (Class<Identifiable>) ResolvableType.forClass(getClass()).getSuperType().resolveGeneric(0);
    }

    protected EntityType<Identifiable> getEntityType() {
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


    public void delete(T e) {
        getRepository().delete(e);
    }


    public Page<T> getAll(Pageable pageable) {
        return getRepository().findAll(pageable);
    }


    public Page<T> getALLFiltered(Map<String, String> filterParams, Pageable pageable) {

        return this.getALLFiltered(filterParams, pageable, IdSpecification.conjunction());
    }

    public Page<T> getALLFiltered(Map<String, String> filterParams, Pageable pageable, Specification spec) {

        EntityType<Identifiable> entityType = getEntityType();

        Specification newSpec = IdSpecification.getALLFiltered(filterParams, entityType, spec);

        return getRepository().findAll(newSpec, pageable);
    }

}
