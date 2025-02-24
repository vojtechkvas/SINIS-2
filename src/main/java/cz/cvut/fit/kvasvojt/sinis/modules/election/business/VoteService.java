package cz.cvut.fit.kvasvojt.sinis.modules.election.business;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.AbstractRecordableEntityService;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.MemberDoesNotHaveValidMembershipException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.abstract_classes.repository.RecordableEntityJpaRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.exception.MaximumVotesPerUserExceeded;
import cz.cvut.fit.kvasvojt.sinis.modules.election.business.exception.MemberCannotVoteException;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Election;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.Vote;
import cz.cvut.fit.kvasvojt.sinis.modules.election.domain.enums.ElectionTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.election.repository.VoteRepository;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.enums.DormitoryEnum;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.MembershipTypeService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.enums.MembershipTypeEnum;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;


@Service
public class VoteService extends AbstractRecordableEntityService<Vote> {
    private final VoteRepository voteRepository;
    private final CandidateService candidateService;
    private final MembershipTypeService membershipTypeService;

    public VoteService(VoteRepository voteRepository, CandidateService candidateService, MembershipTypeService membershipTypeService) {
        this.voteRepository = voteRepository;
        this.candidateService = candidateService;
        this.membershipTypeService = membershipTypeService;
    }

    @Override
    protected RecordableEntityJpaRepository<Vote, Long> getRepository() {
        return this.voteRepository;
    }

    public Iterable<Vote> getByElectionId(Long electionsId) {
        return voteRepository.findByElectionId(electionsId);

    }

    @Override
    public Vote create(Vote e) {

        if (!(e.getElection().getElectionStart().isBefore(LocalDateTime.now()) && LocalDateTime.now().isBefore(e.getElection().getElectionStop()))) {
            throw new TimeConflictException("Time conflict vote can be created between: " + e.getElection().getElectionStart() + " and " + e.getElection().getElectionStop());
        }

        if (voteRepository.memberAlreadyVoted(e.getElection(), e.getMember())) {
            throw new MemberCannotVoteException("Member id = " + e.getMember().getIdMember() + " already voted.");
        }

        if (!this.canMemberVote(e)) {
            throw new MemberCannotVoteException("Member id = " + e.getMember().getIdMember() + " cannot vote in this election.");
        }

        return super.create(e);
    }


    private boolean canMemberVote(Vote e) {

        if (!membershipTypeService.getCurrentValidMembershipTypes(e.getMember()).contains(MembershipTypeEnum.BASIC_MEMBERSHIP)) {
            throw new MemberDoesNotHaveValidMembershipException("Member has to own " + MembershipTypeEnum.BASIC_MEMBERSHIP);
        }

        if (e.getElection().isDeleted()) {
            return false;
        }
        if (e.getMember().isDeleted()) {
            return false;
        }
        if (!e.getMember().isIdentityCheck()) {
            return false;
        }

        if (e.getElection().getElectionType().getType() == ElectionTypeEnum.DEJVICKA_REPRESENTATIVE) {
            return voteRepository.canMemberVote(e.getMember(), DormitoryEnum.DEJVICKA);
        } else if (e.getElection().getElectionType().getType() == ElectionTypeEnum.SINKULEHO_REPRESENTATIVE) {
            return voteRepository.canMemberVote(e.getMember(), DormitoryEnum.SINKULE);
        }

        return voteRepository.isValidVoter(e.getMember());
    }

    @Transactional
    public void addOnlineVotes(List<Long> candidates) {

        if (candidates.isEmpty()) {
            return;
        }


        Election election = candidateService.getNotDeletedEntityById(candidates.getFirst()).getElection();
        Long electionId = election.getIdElection();

        if (candidates.size() > election.getElectionType().getMaxVotesPerUser()) {
            throw new MaximumVotesPerUserExceeded("Maximum vote count per user exceeded. Allowed " + election.getElectionType().getMaxVotesPerUser() + ", given " + candidates.size());
        }


        for (Long candidateId : candidates) {

            Candidate candidate = (candidateService.getNotDeletedEntityById(candidateId));

            if (!electionId.equals(candidate.getElection().getIdElection())) {
                throw new MemberCannotVoteException("Candidates do not belong into same elections. Problem with candidates " + candidates.getFirst() + " and " + candidateId);
            }

            candidateService.addVoteTo(candidate);
        }

    }
}
