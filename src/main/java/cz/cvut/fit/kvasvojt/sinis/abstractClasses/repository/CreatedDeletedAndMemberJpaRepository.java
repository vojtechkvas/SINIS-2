package cz.cvut.fit.kvasvojt.sinis.abstractClasses.repository;

import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;

@NoRepositoryBean
public interface CreatedDeletedAndMemberJpaRepository<T, ID extends Serializable> extends CreatedDeletedJpaRepository<T, ID> {

    Iterable<T> findByMemberIdAndDeletedAtIsNull(Long idMember);

    Iterable<T> findByMemberId(Long idMember);
}
