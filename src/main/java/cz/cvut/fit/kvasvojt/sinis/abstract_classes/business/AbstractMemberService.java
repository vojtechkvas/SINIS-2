package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.MemberRecordJpaRepository;

public abstract class AbstractMemberService<T extends RecordableMember> extends AbstractDeleteService<T> {

    public Iterable<T> getByMemberId(Long idMember, boolean isNotDeleted) {
        if (isNotDeleted) {
            return getRepository().findByMemberIdAndDeletedAtIsNullOrderByCreatedAt(idMember);
        } else {
            return getRepository().findByMemberIdOrderByCreatedAt(idMember);
        }
    }

    @Override
    protected abstract MemberRecordJpaRepository<T, Long> getRepository();
}
