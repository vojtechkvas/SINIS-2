package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.MemberDoesNotHaveValidMembershipException;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.TimeConflictException;
import cz.cvut.fit.kvasvojt.sinis.election.business.exception.MemberCannotVoteException;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Candidate;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Vote;
import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ElectionTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.election.repository.VoteRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.DormitoryEnum;
import cz.cvut.fit.kvasvojt.sinis.payment.business.MembershipTypeService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.enums.MembershipTypeEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


@Service
public class VoteService extends AbstractService<Vote> {
    private final VoteRepository voteRepository;
    private final CandidateService candidateService;
    private final MembershipTypeService membershipTypeService;

    public VoteService(VoteRepository voteRepository, CandidateService candidateService, MembershipTypeService membershipTypeService) {
        this.voteRepository = voteRepository;
        this.candidateService = candidateService;
        this.membershipTypeService = membershipTypeService;
    }

    @Override
    protected JpaRepository<Vote, Long> getRepository() {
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


    public void addOnlineVotes(List<Long> candidates) {

        if (candidates.isEmpty()) {
            return;
        }

        List<Candidate> candidatesList = new ArrayList<>();


        Long electionId = candidateService.getNotDeletedEntityById(candidates.getFirst()).getElection().getIdElection();
        for (Long candidateId : candidates) {

            Candidate candidate = (candidateService.getNotDeletedEntityById(candidateId)
            );

            if (electionId != candidate.getElection().getIdElection()) {
                throw new MemberCannotVoteException("Candidates do not belong into same elections. Problem with candidates " + candidates.getFirst() + " and " + candidateId);
            }

            candidatesList.add(candidate);
        }

        candidatesList.forEach(Candidate::addVote);
    }
/*
    public boolean canVote(Vote newVote) {

        if (newVote.getMember().isDeleted() || !newVote.getMember().isIdentityCheck()) {
            return false;
        }


        if (newVote.getElection().getElectionType().getType() == ElectionTypeEnum.SINKULEHO_REPRESENTATIVE) {
            return newVote.getMember().getRoomAccommodations()
                    .stream()
                    .anyMatch(roomAccommodation -> !roomAccommodation.isDeleted() &&
                            roomAccommodation.getRoom().getDormitory() == DormitoryEnum.SINKULE
                    );

        }
        if (newVote.getElection().getElectionType().getType() == ElectionTypeEnum.DEJVICKA_REPRESENTATIVE) {
            return newVote.getMember().getRoomAccommodations()
                    .stream()
                    .anyMatch(roomAccommodation -> !roomAccommodation.isDeleted() &&
                            roomAccommodation.getRoom().getDormitory() == DormitoryEnum.DEJVICKA
                    );
        }

        if (membershipTypeService.getCurrentValidMembershipTypes(newVote.getMember()).contains(MembershipTypeEnum.BASIC_MEMBERSHIP)) {
            return true;
        }

        return false;
    }*/
}
