package cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.Specification;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.BlockAccess;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.BlockAccessTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.*;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;


public class MemberRecordSpecification extends RecordableDeleteEntitySpecification {


    public static Specification<RecordableMember> isFreeInternetAccessAllowed(int freePreRegistration, int freeIdentityCheck) {
        return (Root<RecordableMember> root, CriteriaQuery<?> query, CriteriaBuilder cb) -> {
            Join<RecordableMember, Member> memberJoin = root.join("member");


            Predicate identityCheckPredicate = cb.and(
                    cb.equal(memberJoin.get("identityCheck"), true),
                    cb.lessThan(
                            cb.function("DATE_PART", Integer.class, cb.literal("day"),
                                    cb.function("AGE", java.sql.Timestamp.class, cb.currentTimestamp(), memberJoin.get("identityCheckAt"))
                            ).as(Integer.class),
                            freeIdentityCheck
                    )

            );

            Predicate preRegistrationPredicate =
                    cb.lessThan(
                            cb.function("DATE_PART", Integer.class, cb.literal("day"),
                                    cb.function("AGE", java.sql.Timestamp.class, cb.currentTimestamp(), memberJoin.get("createdAt"))
                            ).as(Integer.class),
                            freePreRegistration
                    );


            return cb.or(identityCheckPredicate, preRegistrationPredicate);
        };
    }


}
