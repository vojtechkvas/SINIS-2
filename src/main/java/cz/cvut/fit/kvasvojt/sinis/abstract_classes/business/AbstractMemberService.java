package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public abstract class AbstractMemberService<T extends RecordableMember> extends AbstractDeleteService<T> {

    public Page<T> getByMemberId(Pageable pageable, Long idMember, boolean isNotDeleted) {
        if (isNotDeleted) {
            return getRepository().findByMemberIdAndDeletedAtIsNullOrderByCreatedAt(pageable, idMember);
        } else {
            return getRepository().findByMemberIdOrderByCreatedAt(pageable, idMember);
        }
    }

    public Iterable<T> getByMemberId(Long idMember) {
        return getRepository().findByMemberIdOrderByCreatedAt(idMember);
    }

    @Override
    protected abstract MemberRecordJpaRepository<T, Long> getRepository();
}
