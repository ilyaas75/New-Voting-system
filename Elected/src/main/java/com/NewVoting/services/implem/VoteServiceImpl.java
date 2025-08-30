package com.NewVoting.services.implem;

import com.NewVoting.dtos.request.VoteRequestDTO;
import com.NewVoting.dtos.response.VoteResponseDTO;
import com.NewVoting.exceptions.ResourceNotFoundException;
import com.NewVoting.mapper.VoteMapper;
import com.NewVoting.models.Vote;
import com.NewVoting.repository.VoteRepository;
import com.NewVoting.services.VoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VoteServiceImpl implements VoteService {

    @Autowired
    private VoteRepository voteRepository;

    @Autowired
    private VoteMapper voteMapper;

//    @Override
//    public VoteResponseDTO createVote(VoteRequestDTO dto) {
//        voteRepository.findByVoterIdAndPollId(dto.getUserId(), dto.getPollId()).ifPresent(v -> {
//            throw new IllegalStateException("User has already voted in this poll.");
//        });
//
//        Vote vote = voteMapper.toEntity(dto);
//        return voteMapper.toDTO(voteRepository.save(vote));
//    }
@Override
public VoteResponseDTO createVote(VoteRequestDTO dto) {
    voteRepository.findByVoterIdAndPollId(dto.getUserId(), dto.getPollId()).ifPresent(v -> {
        throw new IllegalStateException("User has already voted in this poll.");
    });

    Vote vote = voteMapper.toEntity(dto);
    vote = voteRepository.save(vote); // ✅ Now saved to DB
    return voteMapper.toDTO(vote);
}


    @Override
    public VoteResponseDTO getVote(Long id) {
        Vote vote = voteRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Vote not found"));
        return voteMapper.toDTO(vote);
    }

    @Override
    public List<VoteResponseDTO> getVotesByPollId(Long pollId) {
        return voteRepository.findByPollId(pollId).stream()
            .map(voteMapper::toDTO)
            .collect(Collectors.toList());
    }

    @Override
    public void deleteVote(Long id) {
        voteRepository.deleteById(id);
    }

}
