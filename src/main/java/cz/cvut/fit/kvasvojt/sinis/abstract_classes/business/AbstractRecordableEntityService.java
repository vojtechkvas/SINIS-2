package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableEntity;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableEntityJpaRepository;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.metamodel.EntityType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.text.Normalizer;
import java.util.Map;

public abstract class AbstractRecordableEntityService<T extends RecordableEntity> extends AbstractService<T> {


    @Override
    protected abstract RecordableEntityJpaRepository<T, Long> getRepository();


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
                entityType.getSingularAttribute(attribute);
                String normalizedValue = normalizeText(value.toLowerCase());

                spec = spec.and((root, query, cb) -> {
                    Expression<String> column = cb.lower(root.get(attribute));
                    Expression<String> normalizedColumn = cb.function("unaccent", String.class, column);

                    return cb.like(normalizedColumn, "%" + normalizedValue + "%");
                });

            } catch (IllegalArgumentException e) {
                // Attribute doesn't exist, skip it
            }
        }

        return getRepository().findAll(spec, pageable);
    }


    protected String normalizeText(String input) {
        return Normalizer.normalize(input, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", ""); // Removes diacritics
    }
}
