package cz.cvut.fit.kvasvojt.sinis.abstractClasses.domain;

import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@MappedSuperclass
public class CreatedDeletedAndMember extends CreatedDeleted {

    @ManyToOne
    @JoinColumn(name = "id_member")
    protected Member member;

    public CreatedDeletedAndMember(
            Member createdBy,
            String createdComment,
            Member member
    ) {
        super(createdBy, createdComment);
        this.member = member;
    }

    public CreatedDeletedAndMember() {
        super();
    }

    @Override
    public Long getId() {
        return null;
    }
}
