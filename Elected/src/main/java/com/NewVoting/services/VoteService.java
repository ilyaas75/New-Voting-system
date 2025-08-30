package com.NewVoting.services;

import com.NewVoting.dtos.request.VoteRequestDTO;
import com.NewVoting.dtos.response.VoteResponseDTO;

import java.util.List;

public interface VoteService {
    VoteResponseDTO createVote(VoteRequestDTO dto);
    VoteResponseDTO getVote(Long id);
    List<VoteResponseDTO> getVotesByPollId(Long pollId);
    void deleteVote(Long id);


}
