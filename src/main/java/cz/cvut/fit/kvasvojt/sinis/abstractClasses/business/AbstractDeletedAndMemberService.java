package cz.cvut.fit.kvasvojt.sinis.abstractClasses.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.CreatedDeletedAndMember;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository.CreatedDeletedAndMemberJpaRepository;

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
