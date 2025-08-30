package com.NewVoting.services.implem;

import com.NewVoting.dtos.request.CandidateRequestDTO;
import com.NewVoting.dtos.response.CandidateResponseDTO;
import com.NewVoting.exceptions.ResourceNotFoundException;
import com.NewVoting.mapper.CandidateMapper;
import com.NewVoting.models.Candidate;
import com.NewVoting.models.PollClass;
import com.NewVoting.repository.CandidateRepository;
import com.NewVoting.repository.PollClassRepository;
import com.NewVoting.services.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CandidateServiceImpl implements CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private CandidateMapper candidateMapper;

    @Autowired
    private PollClassRepository pollClassRepository; // ✅

    @Override
    public CandidateResponseDTO createCandidate(CandidateRequestDTO dto) {
        Candidate candidate = candidateMapper.toEntity(dto);
        return candidateMapper.toDTO(candidateRepository.save(candidate));
    }

    @Override
    public CandidateResponseDTO getCandidate(Long id) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found"));
        return candidateMapper.toDTO(candidate);
    }

    @Override
    public List<CandidateResponseDTO> getAllCandidates() {
        return candidateRepository.findAll().stream()
                .map(candidateMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<CandidateResponseDTO> getCandidatesByPollId(Long pollId) {
        return candidateRepository.findByPollId(pollId).stream()
                .map(candidateMapper::toDTO)
                .collect(Collectors.toList());
    }

//    @Override
//    public CandidateResponseDTO updateCandidate(Long id, CandidateRequestDTO dto) {
//        Candidate candidate = candidateRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found"));
//
//        candidate.setName(dto.getName());
//        if (!candidate.getPoll().getId().equals(dto.getPollId())) {
//            PollClass poll = new PollClass();
//            poll.setId(dto.getPollId());
//            candidate.setPoll(poll);
//        }
//
//        return candidateMapper.toDTO(candidateRepository.save(candidate));
//    }


    @Override
    public CandidateResponseDTO updateCandidate(Long id, CandidateRequestDTO dto) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found"));

        candidate.setName(dto.getName());

        if (!candidate.getPoll().getId().equals(dto.getPollId())) {
            PollClass poll = pollClassRepository.findById(dto.getPollId())
                    .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
            candidate.setPoll(poll); // ✅ uses injected instance, not class
        }

        return candidateMapper.toDTO(candidateRepository.save(candidate));
    }



    @Override
    public void deleteCandidate(Long id) {
        candidateRepository.deleteById(id);
    }


}
