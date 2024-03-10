package cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
@MappedSuperclass
public abstract class CreatedDeleted extends Created {

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "deleted_at")
    private LocalDateTime deletedAt;

    @ManyToOne
    @JoinColumn(name = "deleted_by", referencedColumnName = "id_member")
    private Member deletedBy;

    @Column(name = "deleted_comment", length = 256)
    private String deletedComment;

    public CreatedDeleted(
            Member createdBy,
            String createdComment
    ) {
        super(createdBy, createdComment);
    }

    public CreatedDeleted() {
        super();
    }

    public void delete(Member deletedBy, String deletedComment) {
        this.deletedAt = LocalDateTime.now();
        this.deletedBy = deletedBy;
        this.deletedComment = deletedComment;

    }

    public boolean isDeleted() {
        return this.deletedAt != null && this.deletedComment != null;
    }

    @PrePersist
    public void enforceDeleteConstraint() {
        if (!((deletedAt == null && deletedBy == null && deletedComment == null) ||
                (deletedAt != null && deletedBy != null && deletedComment != null) ||
                (deletedAt != null && deletedBy == null && deletedComment != null))) {
            throw new IllegalStateException("Invalid delete state: Either all delete fields should be null or all should have values.");
        }
        myPersist();
    }
    protected void myPersist() {
    }
}
