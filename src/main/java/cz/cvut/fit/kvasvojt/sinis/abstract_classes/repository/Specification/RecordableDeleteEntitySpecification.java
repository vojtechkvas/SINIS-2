package cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.Specification;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.springframework.data.jpa.domain.Specification;

public class RecordableDeleteEntitySpecification  extends RecordableEntitySpecification {

    public static Specification<RecordableMember> isNotDeleted() {
        return (Root<RecordableMember> root, CriteriaQuery<?> query, CriteriaBuilder cb) ->
                cb.isNull(root.get("deletedAt"));
    }

}
