package cz.cvut.fit.kvasvojt.sinis.election.domain;

import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.myInterfaces.domain.CreatedDeleted;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "candidate")
public class Candidate extends CreatedDeleted {

    @Id
    @Column(name = "id_candidate")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCandidate;

    @ManyToOne
    @JoinColumn(name = "id_member")
    private Member member;




    public Candidate(Member createdBy,
                             String createdComment,
                             Member member
    ) {
        super(createdBy, createdComment);
        this.member = member;
    }

    public Candidate() {
        super();
    }

    @Override
    public Long getId() {
        return this.idCandidate;
    }
}
