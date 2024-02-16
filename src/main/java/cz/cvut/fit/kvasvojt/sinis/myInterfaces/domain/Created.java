package cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@MappedSuperclass
public class Created implements EntityWithId {

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "created_by", referencedColumnName = "id_member", nullable = false)
    private Member createdBy;

    @Column(name = "created_comment", nullable = false, length = 256)
    private String createdComment;


    public Created(
            Member createdBy,
            String createdComment
    ) {
        this.createdAt = LocalDateTime.now();
        this.createdBy = createdBy;
        this.createdComment = createdComment;
    }

    public Created() {
        this.createdAt = LocalDateTime.now();
        this.createdBy = null;
        this.createdComment = "";

    }

    @Override
    public Long getId() {
        return null;
    }
}
