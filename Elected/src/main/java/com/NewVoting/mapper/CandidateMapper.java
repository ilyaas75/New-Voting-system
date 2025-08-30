package com.NewVoting.mapper;

import com.NewVoting.dtos.request.CandidateRequestDTO;
import com.NewVoting.dtos.response.CandidateResponseDTO;
import com.NewVoting.exceptions.ResourceNotFoundException;
import com.NewVoting.models.Candidate;
import com.NewVoting.models.PollClass;
import com.NewVoting.repository.PollClassRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CandidateMapper {

    @Autowired
    private PollClassRepository pollRepository;

    public Candidate toEntity(CandidateRequestDTO dto) {
        Candidate candidate = new Candidate();
        candidate.setName(dto.getName());

        PollClass poll = pollRepository.findById(dto.getPollId())
            .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
        candidate.setPoll(poll);

        return candidate;
    }

    public CandidateResponseDTO toDTO(Candidate candidate) {
        CandidateResponseDTO dto = new CandidateResponseDTO();
        dto.setId(candidate.getId());
        dto.setName(candidate.getName());
        dto.setPollId(candidate.getPoll().getId());
        dto.setPollTitle(candidate.getPoll().getTitle());
        return dto;
    }

}
