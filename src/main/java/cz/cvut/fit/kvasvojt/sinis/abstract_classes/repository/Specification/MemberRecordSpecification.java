package cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.Specification;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.domain.RecordableMember;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.BlockAccess;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.BlockAccessTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.*;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import jakarta.persistence.criteria.*;
import jakarta.persistence.metamodel.Attribute;
import jakarta.persistence.metamodel.EntityType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.jpa.domain.Specification;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;


public class MemberRecordSpecification extends RecordableDeleteEntitySpecification {

    private static final Logger logger = LoggerFactory.getLogger(MemberRecordSpecification.class);


    public static Specification getALLFilteredByMemberParams(Map<String, String> filterParams, EntityType<Member> entityType, Specification spec) {


        for (Map.Entry<String, String> entry : filterParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();


            String[] split = key.split("_");

            if (split.length != 2) {
                continue;
            }

            if (!split[0].equals("member")) {
                continue;
            }
            String attribute = split[1];


            try {
                Attribute<?, ?> attr = entityType.getAttribute(attribute);


                entityType.getSingularAttribute(attribute);

                String normalizedValue = normalizeText(value.toLowerCase());

                spec = spec.and((root, query, cb) -> {

                    Join<RecordableMember, Member> memberJoin = root.join("member");

                    Class<?> attrType = attr.getJavaType();


                    Expression<String> column = memberJoin.get(attribute);

                    Expression<String> normalizedColumn = column;


                    if (attr.getJavaType() == String.class) {
                        column = cb.lower(memberJoin.get(attribute));

                        normalizedColumn = cb.function("unaccent", String.class, column);


                    } else if (attrType == Date.class ||
                            attrType == LocalDate.class ||
                            attrType == LocalDateTime.class ||
                            attrType == Timestamp.class) {
                        // For date/time fields, convert to string first
                        normalizedColumn = cb.function(
                                "to_char",
                                String.class,
                                memberJoin.get(attribute),
                                cb.literal("YYYY-MM-DD HH24:MI:SS")
                        );

                    } else if (attrType == Double.class ||
                            attrType == Float.class ||
                            attrType == Integer.class ||
                            attrType == int.class ||
                            attrType == double.class ||
                            attrType == Long.class ||
                            attrType == Short.class) {
                        // Normalize numeric fields
                        normalizedColumn = cb.function(
                                "to_char",  // Convert number to string
                                String.class,
                                memberJoin.get(attribute),
                                cb.literal("999999999D99") // PostgreSQL numeric format
                        );

                    } else if (attrType == Boolean.class || attrType == boolean.class) {

                        normalizedColumn = cb.concat(memberJoin.get(attribute), cb.literal(""));

                    } else {
                        Expression<String> columnAsString = cb.function(
                                "cast",
                                String.class,
                                memberJoin.get(attribute),
                                cb.literal("text")
                        );

                    }
                    return cb.like(normalizedColumn, "%" + normalizedValue + "%");

                });

            } catch (IllegalArgumentException e) {
                // Attribute doesn't exist, skip it
                logger.info(e.getMessage());
            }
        }

        return spec;
    }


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
