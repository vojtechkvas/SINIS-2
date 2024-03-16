package cz.cvut.fit.kvasvojt.sinis.myInterfaces.business;

import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeletedAndMember;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository.CreatedDeletedAndMemberJpaRepository;

public abstract class AbstractDeletedAndMemberService<T extends CreatedDeletedAndMember> extends AbstractDeletedService<T> {

    public Iterable<T> getByMemberId(Long idMember, Boolean isNotDeleted) {
        if (isNotDeleted) {
            return getRepository().findByMemberIdAndDeletedAtIsNull(idMember);
        } else {
            return getRepository().findByMemberId(idMember);
        }
    }

    @Override
    protected abstract CreatedDeletedAndMemberJpaRepository<T, Long> getRepository();
}
