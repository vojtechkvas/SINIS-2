package cz.cvut.fit.kvasvojt.sinis.myInterfaces.repository;

import org.springframework.data.repository.NoRepositoryBean;

import java.io.Serializable;
import java.util.List;

@NoRepositoryBean
public interface CreatedDeletedAndMemberJpaRepository<T, ID extends Serializable> extends CreatedDeletedJpaRepository<T, ID> {

    Iterable<T> findByMemberIdAndDeletedAtIsNull(Long memberId);
    List<T> findByMemberId(Long memberId);
}
