package cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@MappedSuperclass
public class CreatedDeleted implements EntityWithId {

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "created_by", referencedColumnName = "id_member", nullable = false)
    private Member createdBy;

    @Column(name = "created_comment", nullable = false, length = 256)
    private String createdComment;


    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "deleted_at", nullable = true)
    private LocalDateTime deletedAt;

    @ManyToOne
    @JoinColumn(name = "deleted_by", referencedColumnName = "id_member", nullable = true)
    private Member deletedBy;

    @Column(name = "deleted_comment", nullable = true, length = 256)
    private String deletedComment;


    public CreatedDeleted(
            Member createdBy,
            String createdComment
    ) {
        this.createdAt = LocalDateTime.now();
        this.createdBy = createdBy;
        this.createdComment = createdComment;
    }

    public CreatedDeleted() {
        this.createdAt = LocalDateTime.now();
        this.createdBy = null;
        this.createdComment = "";

    }

    public void delete(Member deletedBy, String deletedComment) {
        this.deletedAt = LocalDateTime.now();
        this.deletedBy = deletedBy;
        this.deletedComment = deletedComment;

    }

    public boolean isDeleted() {
        return this.deletedAt != null && this.deletedBy != null && this.deletedComment != null;
    }


    @Override
    public Long getId() {
        return null;
    }


    @PrePersist
    public void enforceDeleteConstraint() {
        if (!((deletedAt == null && deletedBy == null && deletedComment == null) ||
                (deletedAt != null && deletedBy != null && deletedComment != null))) {
            throw new IllegalStateException("Invalid delete state: Either all delete fields should be null or all should have values.");
        }
    }
}
