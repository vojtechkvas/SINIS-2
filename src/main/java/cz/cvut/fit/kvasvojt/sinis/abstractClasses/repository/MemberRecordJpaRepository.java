package cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository;

import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;

@NoRepositoryBean
public interface MemberRecordJpaRepository<T, ID extends Serializable> extends RecordableDeleteEntityJpaRepository<T, ID> {

    Iterable<T> findByMemberIdAndDeletedAtIsNull(Long idMember);

    Iterable<T> findByMemberId(Long idMember);
}
