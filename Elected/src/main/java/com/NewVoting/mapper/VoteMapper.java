package com.NewVoting.mapper;

import com.NewVoting.dtos.request.VoteRequestDTO;
import com.NewVoting.dtos.response.VoteResponseDTO;
import com.NewVoting.exceptions.ResourceNotFoundException;
import com.NewVoting.models.Candidate;
import com.NewVoting.models.PollClass;
import com.NewVoting.models.User;
import com.NewVoting.models.Vote;
import com.NewVoting.repository.CandidateRepository;
import com.NewVoting.repository.PollClassRepository;
import com.NewVoting.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class VoteMapper {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private PollClassRepository pollRepository;

    public Vote toEntity(VoteRequestDTO dto) {
        Vote vote = new Vote();

        User user = userRepository.findById(dto.getUserId())
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Candidate candidate = candidateRepository.findById(dto.getCandidateId())
            .orElseThrow(() -> new ResourceNotFoundException("Candidate not found"));
        PollClass poll = pollRepository.findById(dto.getPollId())
            .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));

        vote.setVoter(user);
        vote.setCandidate(candidate);
        vote.setPoll(poll);
        vote.setCreatedAt(LocalDateTime.now());

        return vote;
    }

    public VoteResponseDTO toDTO(Vote vote) {
        VoteResponseDTO dto = new VoteResponseDTO();
        dto.setId(vote.getId());
        dto.setVoterName(vote.getVoter().getName());
        dto.setCandidateName(vote.getCandidate().getName());
        dto.setPollTitle(vote.getPoll().getTitle());
        dto.setCreatedAt(vote.getCreatedAt());
        return dto;
    }
}
