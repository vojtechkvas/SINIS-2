package cz.cvut.fit.kvasvojt.sinis.abstractClasses.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.MemberRecord;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.MemberRecordJpaRepository;

public abstract class AbstractMemberService<T extends MemberRecord> extends AbstractDeleteService<T> {

    public Iterable<T> getByMemberId(Long idMember, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return getRepository().findByMemberIdAndDeletedAtIsNull(idMember);
        } else {
            return getRepository().findByMemberId(idMember);
        }
    }

    @Override
    protected abstract MemberRecordJpaRepository<T, Long> getRepository();
}
