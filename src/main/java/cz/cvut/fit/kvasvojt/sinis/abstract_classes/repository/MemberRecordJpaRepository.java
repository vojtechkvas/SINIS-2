package cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;

@NoRepositoryBean
public interface MemberRecordJpaRepository<T extends RecordableMember, I extends Serializable> extends RecordableDeleteEntityJpaRepository<T, I> {

    Page<T> findByMemberIdAndDeletedAtIsNullOrderByCreatedAt(Pageable pageable, Long idMember);

    Page<T> findByMemberIdOrderByCreatedAt(Pageable pageable, Long idMember);

    Iterable<T> findByMemberIdOrderByCreatedAt(Long idMember);
}
