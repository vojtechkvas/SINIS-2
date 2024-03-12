package cz.cvut.fit.kvasvojt.sinis.myInterfaces.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeletedAndMember;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedAndMemberJpaRepository;

public abstract class AbstractDeletedAndMemberService<T extends CreatedDeletedAndMember> extends AbstractDeletedService<T> {

    public Iterable<T> getByMemberId(Long memberId, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return getRepository().findByMemberIdAndDeletedAtIsNull(memberId);
        } else {
            return getRepository().findByMemberId(memberId);
        }
    }

    @Override
    protected abstract CreatedDeletedAndMemberJpaRepository<T, Long> getRepository();
}
