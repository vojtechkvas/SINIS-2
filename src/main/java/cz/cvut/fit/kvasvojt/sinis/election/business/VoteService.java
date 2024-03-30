package cz.cvut.fit.kvasvojt.sinis.election.business;

import cz.cvut.fit.kvasvojt.sinis.election.business.exception.MemberCannotVoteException;
import cz.cvut.fit.kvasvojt.sinis.election.domain.Vote;
import cz.cvut.fit.kvasvojt.sinis.election.domain.enums.ElectionTypeEnum;
import cz.cvut.fit.kvasvojt.sinis.election.repository.VoteRepository;
import cz.cvut.fit.kvasvojt.sinis.member.domain.enums.DormitoryEnum;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.exception.TimeConflictException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class VoteService extends AbstractService<Vote> {
    private final VoteRepository voteRepository;

    public VoteService(VoteRepository voteRepository) {
        this.voteRepository = voteRepository;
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
            throw new TimeConflictException("Time conflict vote can be created between: " + e.getElection().getCandidateStart() + " " + e.getElection().getCandidateStop());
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

        if (e.getElection().isDeleted()) {
            return false;
        }

        if (e.getElection().getElectionType().getType() == ElectionTypeEnum.DEJVICKA_REPRESENTATIVE) {
            return voteRepository.canMemberVote(e.getMember(), DormitoryEnum.DEJVICKA);
        } else if (e.getElection().getElectionType().getType() == ElectionTypeEnum.SINKULEHO_REPRESENTATIVE) {
            return voteRepository.canMemberVote(e.getMember(), DormitoryEnum.SINKULE);
        }
        return voteRepository.isValidVoter(e.getMember());
    }
}
