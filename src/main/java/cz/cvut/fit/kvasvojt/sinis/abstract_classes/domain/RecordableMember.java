package cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@MappedSuperclass
public class RecordableMember extends RecordableDeleteEntity {

    @ManyToOne
    @JsonIgnore
    @JoinColumn(name = "id_member")
    protected Member member;

    protected RecordableMember(
            Member createdBy,
            String createdComment,
            Member member
    ) {
        super(createdBy, createdComment);
        this.member = member;
    }

    public RecordableMember() {
        super();
    }

    @Override
    public Long getId() {
        return null;
    }
}
