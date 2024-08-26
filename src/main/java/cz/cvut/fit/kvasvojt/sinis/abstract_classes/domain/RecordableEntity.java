package cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@MappedSuperclass
public abstract class RecordableEntity implements Identifiable {

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", nullable = false, updatable = false)
    protected LocalDateTime createdAt;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "created_by", referencedColumnName = "id_member")
    protected Member createdBy;

    @Column(name = "created_comment", nullable = false, length = 256, updatable = false)
    protected String createdComment;


    protected RecordableEntity(
            Member createdBy,
            String createdComment
    ) {
        this.createdAt = LocalDateTime.now();
        this.createdBy = createdBy;
        this.createdComment = createdComment;
    }

    protected RecordableEntity() {
        this.createdAt = LocalDateTime.now();
        this.createdBy = null;
        this.createdComment = "";
    }
}
