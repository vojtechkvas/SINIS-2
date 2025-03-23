package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.EntityAlreadyCreatedException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.Identifiable;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.IdJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableEntityJpaRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.metamodel.Attribute;
import jakarta.persistence.metamodel.EntityType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ResolvableType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.text.Normalizer;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Date;
import java.util.Map;

@Service
public abstract class AbstractService<T extends Identifiable> {

    private static final Logger logger = LoggerFactory.getLogger(AbstractService.class);


    @PersistenceContext
    protected EntityManager entityManager;

  //  protected abstract JpaRepository<T, Long> getRepository();

    protected abstract IdJpaRepository<T, Long> getRepository();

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


    public void delete(T e) {
        getRepository().delete(e);
    }





    public Page<T> getAll(Pageable pageable) {
        return getRepository().findAll(pageable);
    }


    public Page<T> getALLFiltered(Map<String, String> filterParams, Pageable pageable) {
        Specification<T> spec = Specification.where((root, query, cb) -> cb.conjunction());

        return this.getALLFiltered(filterParams, pageable, spec);
    }

    public Page<T> getALLFiltered(Map<String, String> filterParams, Pageable pageable, Specification spec) {


        EntityType<T> entityType = getEntityType();

        for (Map.Entry<String, String> entry : filterParams.entrySet()) {
            String attribute = entry.getKey();
            String value = entry.getValue();

            try {
                Attribute<?, ?> attr = entityType.getAttribute(attribute);

                entityType.getSingularAttribute(attribute);

                String normalizedValue = normalizeText(value.toLowerCase());

                spec = spec.and((root, query, cb) -> {

                    Class<?> attrType = attr.getJavaType();
                    Expression<String> column = root.get(attribute);

                    Expression<String> normalizedColumn = column;

                    if (attr.getJavaType() == String.class) {
                        column = cb.lower(root.get(attribute));

                        normalizedColumn = cb.function("unaccent", String.class, column);


                    } else if (attrType == Date.class ||
                            attrType == LocalDate.class ||
                            attrType == LocalDateTime.class ||
                            attrType == Timestamp.class) {
                        // For date/time fields, convert to string first
                        normalizedColumn = cb.function(
                                "to_char",
                                String.class,
                                root.get(attribute),
                                cb.literal("YYYY-MM-DD HH24:MI:SS")
                        );

                    } else if (attrType == Double.class ||
                            attrType == Float.class ||
                            attrType == Integer.class ||
                            attrType == int.class ||
                            attrType == double.class ||
                            attrType == Long.class ||
                            attrType == Short.class) {
                        // Normalize numeric fields
                        normalizedColumn = cb.function(
                                "to_char",  // Convert number to string
                                String.class,
                                root.get(attribute),
                                cb.literal("999999999D99") // PostgreSQL numeric format
                        );

                    } else if (attrType == Boolean.class || attrType == boolean.class) {

                        normalizedColumn = cb.concat(root.get(attribute), cb.literal(""));

                    } else {
                        Expression<String> columnAsString = cb.function(
                                "cast",
                                String.class,
                                root.get(attribute),
                                cb.literal("text")
                        );

                    }
                    return cb.like(normalizedColumn, "%" + normalizedValue + "%");

                });

            } catch (IllegalArgumentException e) {
                // Attribute doesn't exist, skip it
                logger.info(e.getMessage());
            }
        }

        return getRepository().findAll(spec, pageable);
    }


    protected String normalizeText(String input) {
        return Normalizer.normalize(input, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", ""); // Removes diacritics
    }
}
