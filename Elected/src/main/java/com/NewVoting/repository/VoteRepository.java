//package com.NewVoting.repository;
//
//import com.NewVoting.models.Vote;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//import java.util.List;
//import java.util.Optional;
//
//public interface VoteRepository extends JpaRepository<Vote, Long> {
//    Optional<Vote> findByVoterIdAndPollId(Long voterId, Long pollId);
//    List<Vote> findByPollId(Long pollId);
//}
package com.NewVoting.repository;

import com.NewVoting.models.Vote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VoteRepository extends JpaRepository<Vote, Long> {
    // Check if a voter has already voted in a specific poll
    Optional<Vote> findByVoterIdAndPollId(Long voterId, Long pollId);

    // Get all votes for a specific poll
    List<Vote> findByPollId(Long pollId);

    // Count all votes for a specific candidate
    Long countByCandidateId(Long candidateId);
}
