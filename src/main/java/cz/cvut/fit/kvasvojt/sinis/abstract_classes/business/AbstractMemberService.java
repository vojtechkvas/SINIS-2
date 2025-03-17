package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;
import jakarta.persistence.criteria.Expression;
import jakarta.persistence.metamodel.EntityType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.text.Normalizer;
import java.util.Map;

public abstract class AbstractMemberService<T extends RecordableMember> extends AbstractDeleteService<T> {


    @Override
    protected abstract MemberRecordJpaRepository<T, Long> getRepository();


    public Page<T> getByMemberId(Pageable pageable, Long idMember, boolean isNotDeleted) {
        if (isNotDeleted) {
            return getRepository().findByMemberIdAndDeletedAtIsNull(pageable, idMember);
        } else {
            return getRepository().findByMemberId(pageable, idMember);
        }
    }

    public Iterable<T> getByMemberId(Long idMember) {
        return getRepository().findByMemberIdOrderByCreatedAt(idMember);
    }



    public Page<T> getByMemberIdDeletable(Long idMember, boolean isNotDeleted, Map<String, String> filterParams, Pageable pageable) {
        Specification<T> spec = Specification.where((root, query, cb) ->
                cb.equal(root.get("member").get("id"), idMember)
        );

        return  this.getALLDeletableFiltered(isNotDeleted, filterParams, pageable, spec);

    }
/*
    public Page<T> getByMemberIdDeletable(Long idMember, boolean isNotDeleted, Map<String, String> filterParams, Pageable pageable) {
        Specification<T> spec = Specification.where((root, query, cb) ->
                cb.equal(root.get("member").get("id"), idMember) // Filter by member ID
        );

        if (isNotDeleted) {
            spec = spec.and((root, query, cb) -> cb.isNull(root.get("deletedAt")));
        }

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
*/
}
