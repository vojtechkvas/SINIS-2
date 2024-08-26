package cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@MappedSuperclass
public abstract class RecordableDeleteEntity extends RecordableEntity {

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "deleted_at")
    protected LocalDateTime deletedAt;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "deleted_by", referencedColumnName = "id_member")
    protected Member deletedBy;

    @Column(name = "deleted_comment", length = 256)
    protected String deletedComment;

    protected RecordableDeleteEntity(
            Member createdBy,
            String createdComment
    ) {
        super(createdBy, createdComment);
    }

    protected RecordableDeleteEntity(
    ) {
        super();
    }

    public void delete(Member deletedBy, String deletedComment) {
        this.deletedAt = LocalDateTime.now();
        this.deletedBy = deletedBy;
        this.deletedComment = deletedComment;

    }

    public boolean isDeleted() {
        return this.deletedAt != null;
    }

    @PrePersist
    public void enforceDeleteConstraint() {
        if (!((deletedAt == null && deletedBy == null && deletedComment == null) || (deletedAt != null && deletedComment != null))) {
            throw new IllegalStateException("Invalid delete state: Either all delete fields should be null or all should have values.");
        }
        myPersist();
    }

    protected void myPersist() {
    }
}
