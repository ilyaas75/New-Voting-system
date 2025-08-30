//package com.NewVoting.services.implem;
//
//import com.NewVoting.dtos.request.PollClassRequestDTO;
//import com.NewVoting.dtos.response.PollClassResponseDTO;
//import com.NewVoting.exceptions.ResourceNotFoundException;
//import com.NewVoting.mapper.PollClassMapper;
//import com.NewVoting.models.PollClass;
//import com.NewVoting.repository.PollClassRepository;
//import com.NewVoting.services.PollClassService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//public class PollClassServiceImpl implements PollClassService {
//
//    @Autowired
//    private PollClassRepository pollRepository;
//
//    @Autowired
//    private PollClassMapper pollMapper;
//
//    @Override
//    public PollClassResponseDTO createPoll(PollClassRequestDTO dto) {
//        PollClass poll = pollMapper.toEntity(dto);
//        return pollMapper.toDTO(pollRepository.save(poll));
//    }
//
//    @Override
//    public PollClassResponseDTO getPoll(Long id) {
//        PollClass poll = pollRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
//        return pollMapper.toDTO(poll);
//    }
//
//    @Override
//    public List<PollClassResponseDTO> getAllPolls() {
//        return pollRepository.findAll().stream()
//                .map(pollMapper::toDTO)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public PollClassResponseDTO updatePoll(Long id, PollClassRequestDTO dto) {
//        PollClass poll = pollRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
//        poll.setTitle(dto.getTitle());
//        poll.setDescription(dto.getDescription());
//        poll.setStatus(dto.getStatus());
//        return pollMapper.toDTO(pollRepository.save(poll));
//    }
//
//    @Override
//    public void deletePoll(Long id) {
//        pollRepository.deleteById(id);
//    }
//}

package com.NewVoting.services.implem;

import com.NewVoting.dtos.request.PollClassRequestDTO;
import com.NewVoting.dtos.response.PollClassResponseDTO;
import com.NewVoting.dtos.response.PollResultResponseDTO;
import com.NewVoting.exceptions.ResourceNotFoundException;
import com.NewVoting.mapper.PollClassMapper;
import com.NewVoting.models.Candidate;
import com.NewVoting.models.PollClass;
import com.NewVoting.models.User;
import com.NewVoting.repository.CandidateRepository;
import com.NewVoting.repository.PollClassRepository;
import com.NewVoting.repository.VoteRepository;
import com.NewVoting.repository.UserRepository;
import com.NewVoting.services.PollClassService;
import com.NewVoting.exceptions.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class PollClassServiceImpl implements PollClassService {

    private final PollClassRepository pollRepository;
    private final PollClassMapper pollMapper;
    private final CandidateRepository candidateRepository;
    private final VoteRepository voteRepository;
    private final UserRepository userRepository;

    @Autowired
    public PollClassServiceImpl(PollClassRepository pollRepository,
                                PollClassMapper pollMapper,
                                CandidateRepository candidateRepository,
                                VoteRepository voteRepository,
                                UserRepository userRepository) {
        this.pollRepository = pollRepository;
        this.pollMapper = pollMapper;
        this.candidateRepository = candidateRepository;
        this.voteRepository = voteRepository;
        this.userRepository = userRepository;
    }

    @Override
    public PollClassResponseDTO createPoll(PollClassRequestDTO dto) {
        PollClass poll = pollMapper.toEntity(dto);
        // Set createdBy using createdById from DTO
        if (dto.getCreatedById() != null) {
            User user = userRepository.findById(dto.getCreatedById())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
            poll.setCreatedBy(user);
        } else {
            throw new BadRequestException("createdById is required");
        }
        return pollMapper.toDTO(pollRepository.save(poll));
    }

    @Override
    public PollClassResponseDTO getPoll(Long id) {
        PollClass poll = pollRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
        return pollMapper.toDTO(poll);
    }

    @Override
    public List<PollClassResponseDTO> getAllPolls() {
        return pollRepository.findAll().stream()
                .map(pollMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PollClassResponseDTO updatePoll(Long id, PollClassRequestDTO dto) {
        PollClass poll = pollRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
        poll.setTitle(dto.getTitle());
        poll.setDescription(dto.getDescription());
        poll.setStatus(dto.getStatus());
        return pollMapper.toDTO(pollRepository.save(poll));
    }

    @Override
    public void deletePoll(Long id) {
        pollRepository.deleteById(id);
    }

    @Override
    public PollResultResponseDTO getPollResults(Long pollId) {
        // Get the poll
        PollClass poll = pollRepository.findById(pollId)
                .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));

        // Get all candidates for this poll
        List<Candidate> candidates = candidateRepository.findByPollId(pollId);

        // Count votes for each candidate
        Map<String, Long> candidateVotes = candidates.stream()
                .collect(Collectors.toMap(
                        Candidate::getName,
                        candidate -> voteRepository.countByCandidateId(candidate.getId())
                ));

        // Calculate total votes
        Long totalVotes = candidateVotes.values().stream()
                .mapToLong(Long::longValue)
                .sum();

        // Determine winner
        String winner = candidateVotes.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("No winner yet");

        // Build and return results
        return PollResultResponseDTO.builder()
                .pollId(pollId)
                .pollTitle(poll.getTitle())
                .candidateVotes(candidateVotes)
                .totalVotes(totalVotes)
                .winner(winner)
                .build();
    }
}
//package com.NewVoting.services.implem;
//
//import com.NewVoting.dtos.request.PollClassRequestDTO;
//import com.NewVoting.dtos.response.PollClassResponseDTO;
//import com.NewVoting.dtos.response.PollResultResponseDTO;
//import com.NewVoting.exceptions.ResourceNotFoundException;
//import com.NewVoting.mapper.PollClassMapper;
//import com.NewVoting.models.Candidate;
//import com.NewVoting.models.PollClass;
//import com.NewVoting.repository.CandidateRepository;
//import com.NewVoting.repository.PollClassRepository;
//import com.NewVoting.repository.VoteRepository;
//import com.NewVoting.services.PollClassService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.Map;
//import java.util.stream.Collectors;
//
//@Service
//public class PollClassServiceImpl implements PollClassService {
//
//    private final PollClassRepository pollRepository;
//    private final PollClassMapper pollMapper;
//    private final CandidateRepository candidateRepository;
//    private final VoteRepository voteRepository;
//
//    @Autowired
//    public PollClassServiceImpl(PollClassRepository pollRepository,
//                                PollClassMapper pollMapper,
//                                CandidateRepository candidateRepository,
//                                VoteRepository voteRepository) {
//        this.pollRepository = pollRepository;
//        this.pollMapper = pollMapper;
//        this.candidateRepository = candidateRepository;
//        this.voteRepository = voteRepository;
//    }
//
//    @Override
//    public PollClassResponseDTO createPoll(PollClassRequestDTO dto) {
//        PollClass poll = pollMapper.toEntity(dto);
//        return pollMapper.toDTO(pollRepository.save(poll));
//    }
//
//    @Override
//    public PollClassResponseDTO getPoll(Long id) {
//        PollClass poll = pollRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
//        return pollMapper.toDTO(poll);
//    }
//
//    @Override
//    public List<PollClassResponseDTO> getAllPolls() {
//        return pollRepository.findAll().stream()
//                .map(pollMapper::toDTO)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public PollClassResponseDTO updatePoll(Long id, PollClassRequestDTO dto) {
//        PollClass poll = pollRepository.findById(id)
//                .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
//        poll.setTitle(dto.getTitle());
//        poll.setDescription(dto.getDescription());
//        poll.setStatus(dto.getStatus());
//        return pollMapper.toDTO(pollRepository.save(poll));
//    }
//
//    @Override
//    public void deletePoll(Long id) {
//        pollRepository.deleteById(id);
//    }
//
//    @Override
//    public PollResultResponseDTO getPollResults(Long pollId) {
//        // Get the poll
//        PollClass poll = pollRepository.findById(pollId)
//                .orElseThrow(() -> new ResourceNotFoundException("Poll not found"));
//
//        // Get all candidates for this poll
//        List<Candidate> candidates = candidateRepository.findByPollId(pollId);
//
//        // Count votes for each candidate
//        Map<String, Long> candidateVotes = candidates.stream()
//                .collect(Collectors.toMap(
//                        Candidate::getName,
//                        candidate -> voteRepository.countByCandidateId(candidate.getId())
//                ));
//
//        // Calculate total votes
//        Long totalVotes = candidateVotes.values().stream()
//                .mapToLong(Long::longValue)
//                .sum();
//
//        // Determine winner
//        String winner = candidateVotes.entrySet().stream()
//                .max(Map.Entry.comparingByValue())
//                .map(Map.Entry::getKey)
//                .orElse("No winner yet");
//
//        // Build and return results
//        return PollResultResponseDTO.builder()
//                .pollId(pollId)
//                .pollTitle(poll.getTitle())
//                .candidateVotes(candidateVotes)
//                .totalVotes(totalVotes)
//                .winner(winner)
//                .build();
//    }
//}
