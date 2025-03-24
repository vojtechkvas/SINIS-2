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


    public static Specification getByIdMember(Long idMember) {

        Specification spec = Specification.where((root, query, cb) ->
                cb.equal(root.get("member").get("id"), idMember)
        );

        return spec;

    }


    public static Specification<RecordableMember> hasValidMembership(MembershipTypeEnum membershipType) {
        return (Root<RecordableMember> root, CriteriaQuery<?> query, CriteriaBuilder cb) -> {
            Join<RecordableMember, Member> memberJoin = root.join("member");
            // Left join to Membership
            Join<Member, Membership> membershipJoin = memberJoin.join("memberships", JoinType.LEFT);

            //  Join<Member, Membership> membershipJoin = memberJoin.join("member", JoinType.LEFT);
            Join<Membership, MembershipType> membershipTypeJoin = membershipJoin.join("membershipType", JoinType.LEFT);
            Join<Membership, Semester> semesterJoin = membershipJoin.join("semester", JoinType.LEFT);
            Join<Membership, PaymentMapping> paymentMappingJoin = membershipJoin.join("paymentMapping", JoinType.LEFT);
            Join<Membership, PaymentMembershipForgiveness> forgivenessJoin = membershipJoin.join("paymentMembershipForgiveness", JoinType.LEFT);

            Predicate membershipCondition = cb.and(
                    cb.isNotNull(membershipJoin),
                    cb.isNotNull(membershipTypeJoin),
                    cb.equal(memberJoin.get("identityCheck"), true),
                    cb.lessThan(semesterJoin.get("startOfSemester"), cb.currentTimestamp()),
                    cb.greaterThan(semesterJoin.get("endOfSemester"), cb.currentTimestamp()),
                    cb.equal(membershipTypeJoin.get("membershipTypeEnum"), membershipType),
                    cb.or(
                            cb.and(
                                    cb.isNull(paymentMappingJoin),
                                    cb.isNotNull(forgivenessJoin),
                                    cb.isNull(forgivenessJoin.get("deletedAt"))
                            ),
                            cb.and(
                                    cb.isNull(forgivenessJoin),
                                    cb.isNotNull(paymentMappingJoin),
                                    cb.isNull(paymentMappingJoin.get("deletedAt"))
                            )
                    )
            );

            return membershipCondition;
        };
    }

    public static Specification<RecordableMember> isNotBlocked(BlockAccessTypeEnum blockAccessTypeEnum) {
        return (Root<RecordableMember> root, CriteriaQuery<?> query, CriteriaBuilder cb) -> {
            Join<RecordableMember, BlockAccess> blockAccessJoin = root.join("member").join("blockAccesses", JoinType.LEFT);
            //     Join<RecordableMember, BlockAccess> blockRecordableMemberJoin = root.join("blockRecordableMembers", JoinType.LEFT);

            Predicate blockAccessPredicate = cb.or(
                    cb.isNull(blockAccessJoin),
                    cb.or(
                            cb.notEqual(blockAccessJoin.get("blockAccessType"), blockAccessTypeEnum),
                            cb.lessThan(cb.currentTimestamp(), blockAccessJoin.get("blockedEnd")),
                            cb.isNotNull(blockAccessJoin.get("deletedAt"))
                    )
            );

            Predicate blockRecordableMemberPredicate = cb.or(
                    cb.isNull(blockAccessJoin),
                    cb.or(
                            cb.lessThan(cb.currentTimestamp(), blockAccessJoin.get("blockedEnd")),
                            cb.isNotNull(blockAccessJoin.get("deletedAt"))
                    )
            );

            return cb.and(blockAccessPredicate, blockRecordableMemberPredicate);
        };
    }


}
