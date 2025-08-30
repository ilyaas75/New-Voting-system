package com.NewVoting.services;

import com.NewVoting.dtos.request.CandidateRequestDTO;
import com.NewVoting.dtos.response.CandidateResponseDTO;

import java.util.List;

public interface CandidateService {
    CandidateResponseDTO createCandidate(CandidateRequestDTO dto);
    CandidateResponseDTO getCandidate(Long id);
    List<CandidateResponseDTO> getAllCandidates();
    List<CandidateResponseDTO> getCandidatesByPollId(Long pollId);
    CandidateResponseDTO updateCandidate(Long id, CandidateRequestDTO dto);
    void deleteCandidate(Long id);
}
