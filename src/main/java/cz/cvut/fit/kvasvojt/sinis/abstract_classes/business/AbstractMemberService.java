package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.Specification.MemberRecordSpecification;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.metamodel.EntityType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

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

        Specification spec = MemberRecordSpecification.getByIdMember(idMember);

        EntityType<Member> memberEntityType = entityManager.getMetamodel().entity(Member.class);
        Specification newSpec = MemberRecordSpecification.getALLFilteredByMemberParams(filterParams, memberEntityType, spec);

        return this.getALLDeletableFiltered(isNotDeleted, filterParams, pageable, newSpec);

    }

    public Page<T> getAllFilteredByMember(boolean isNotDeleted, Map<String, String> filterParams, Pageable pageable) {

        Specification spec = MemberRecordSpecification.conjunction();

        EntityType<Member> memberEntityType = entityManager.getMetamodel().entity(Member.class);
        Specification newSpec = MemberRecordSpecification.getALLFilteredByMemberParams(filterParams, memberEntityType, spec);

        return this.getALLDeletableFiltered(isNotDeleted, filterParams, pageable, newSpec);

    }

    public Page<T> getAllFilteredByMember(Map<String, String> filterParams, Pageable pageable, Specification spec) {


        EntityType<Member> memberEntityType = entityManager.getMetamodel().entity(Member.class);
        Specification newSpec = MemberRecordSpecification.getALLFilteredByMemberParams(filterParams, memberEntityType, spec);

        return this.getALLFiltered(filterParams, pageable, newSpec);

    }
}
