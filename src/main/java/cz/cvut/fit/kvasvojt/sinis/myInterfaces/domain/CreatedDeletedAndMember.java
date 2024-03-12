package cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MappedSuperclass;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@MappedSuperclass
public abstract class CreatedDeletedAndMember extends CreatedDeleted {

    @ManyToOne
    @JoinColumn(name = "id_member")
    private Member member;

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
}
