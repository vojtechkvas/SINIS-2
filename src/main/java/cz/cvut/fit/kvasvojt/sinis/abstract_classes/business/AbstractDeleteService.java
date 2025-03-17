package cz.cvut.fit.kvasvojt.sinis.abstract_classes.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.EntityAlreadyDeletedException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableDeleteEntity;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableDeleteEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.Map;

public abstract class AbstractDeleteService<T extends RecordableDeleteEntity> extends AbstractRecordableEntityService<T> {


    public T delete(Member login, String comment, T entity) {

        if (entity.isDeleted()) {
            throw new EntityAlreadyDeletedException();
        }

        entity.delete(login, comment);
        entity = getRepository().save(entity);
        return entity;
    }


    public T getNotDeletedEntityById(Long id) {
        return getRepository().findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new EntityNotFoundException("Entity with id = " + id + " not found, because does not exist or was deleted."));
    }


    public Page<T> getByDeletedAtIsNotNull(Pageable pageable) {
        return getRepository().findByDeletedAtIsNotNull(pageable);
    }

    public Page<T> getAll(Pageable pageable, boolean isNotDeleted) {
        if (isNotDeleted) {
            return getRepository().findByDeletedAtIsNull(pageable);
        } else {
            return getRepository().findAll(pageable);
        }
    }

    public Page<T> getALLDeletableFiltered(boolean isNotDeleted, Map<String, String> filterParams, Pageable pageable
    ) {
        Specification<T> spec = Specification.where((root, query, cb) -> cb.conjunction());

        return this.getALLDeletableFiltered(isNotDeleted, filterParams, pageable, spec);
    }


    public Page<T> getALLDeletableFiltered(boolean isNotDeleted, Map<String, String> filterParams, Pageable pageable, Specification<T> spec
    ) {
        if (isNotDeleted) {
            spec = spec.and((root, query, cb) -> cb.isNull(root.get("deletedAt")));
        }
        return getALLFiltered(filterParams, pageable, spec);
    }


    @Override
    protected abstract RecordableDeleteEntityJpaRepository<T, Long> getRepository();


}
