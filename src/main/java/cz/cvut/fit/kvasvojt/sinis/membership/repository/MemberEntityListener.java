package cz.cvut.fit.kvasvojt.sinis.membership.repository;

import cz.cvut.fit.kvasvojt.sinis.fitness.domain.FitnessCard;
import cz.cvut.fit.kvasvojt.sinis.fitness.repository.FitnessCardRepository;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.network.domain.Device;
import cz.cvut.fit.kvasvojt.sinis.network.repository.DeviceRepository;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.Membership;
import cz.cvut.fit.kvasvojt.sinis.printer.domain.Transaction;
import cz.cvut.fit.kvasvojt.sinis.printer.repository.TransactionRepository;
import cz.cvut.fit.kvasvojt.sinis.stuff.domain.StuffAssignment;
import cz.cvut.fit.kvasvojt.sinis.stuff.repository.StuffAssignmentRepository;
import jakarta.persistence.PreRemove;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MemberEntityListener {
    public MemberEntityListener( ) {

    }

    @PreRemove
    public void preRemove(Member member) {

        List<FitnessCard> fitnessCards = member.getFitnessCards();

        fitnessCards.forEach(fitnessCard -> {
            fitnessCard.setMember(null);
            if (!fitnessCard.isDeleted()) {

                fitnessCard.delete(member.getDeletionRequestBy(), "Card delete, because of member deletion.");
            }

        });


        List<StuffAssignment> stuffAssignments = member.getStuffAssignments();

        stuffAssignments.forEach(stuffAssignment -> {
            stuffAssignment.setMember(null);
        });

        List<Transaction> transactions = member.getTransactions();

        transactions.forEach(transaction -> {
            transaction.setMember(null);

        });

        List<Membership> memberships = member.getMemberships();

        memberships.forEach(transaction -> {
            transaction.setMember(null);
        });
    }
}
