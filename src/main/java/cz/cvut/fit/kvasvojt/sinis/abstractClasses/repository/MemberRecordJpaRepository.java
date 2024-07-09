package cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain.RecordableMember;
import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;

@NoRepositoryBean
public interface MemberRecordJpaRepository<T extends RecordableMember, ID extends Serializable> extends RecordableDeleteEntityJpaRepository<T, ID> {

    Iterable<T> findByMemberIdAndDeletedAtIsNullOrderByCreatedAt(Long idMember);

    Iterable<T> findByMemberIdOrderByCreatedAt(Long idMember);
}
