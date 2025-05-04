package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableEntity;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.Specification.MemberRecordSpecification;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.Specification.RecordableDeleteEntitySpecification;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.metamodel.EntityType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.Map;

public abstract class AbstractRecordableEntityService<T extends RecordableEntity> extends AbstractService<T> {


    @Override
    protected abstract RecordableEntityJpaRepository<T, Long> getRepository();


    public Page<T> getByMemberIdDeletable(Long idMember, boolean isNotDeleted, Map<String, String> filterParams, Pageable pageable) {

        Specification spec = MemberRecordSpecification.getByIdMember(idMember);

        EntityType<Member> memberEntityType = entityManager.getMetamodel().entity(Member.class);

        Specification newSpec = MemberRecordSpecification.getALLFilteredByMemberParams(filterParams, memberEntityType, spec);

        return this.getALLDeletableFiltered(isNotDeleted, filterParams, pageable, newSpec);

    }


    public Page<T> getALLDeletableFiltered(boolean isNotDeleted, Map<String, String> filterParams, Pageable pageable, Specification<T> spec) {

        if (isNotDeleted) {
            spec = spec.and(RecordableDeleteEntitySpecification.isNotDeleted(spec));
        }
        return getALLFiltered(filterParams, pageable, spec);
    }

}
