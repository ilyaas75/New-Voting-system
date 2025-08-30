//package com.NewVoting.services;
//
//import com.NewVoting.dtos.request.PollClassRequestDTO;
//import com.NewVoting.dtos.response.PollClassResponseDTO;
//
//import java.util.List;
//
//public interface PollClassService {
//    PollClassResponseDTO createPoll(PollClassRequestDTO dto);
//    PollClassResponseDTO getPoll(Long id);
//    List<PollClassResponseDTO> getAllPolls();
//    PollClassResponseDTO updatePoll(Long id, PollClassRequestDTO dto);
//    void deletePoll(Long id);
//}
package com.NewVoting.services;

import com.NewVoting.dtos.request.PollClassRequestDTO;
import com.NewVoting.dtos.response.PollClassResponseDTO;
import com.NewVoting.dtos.response.PollResultResponseDTO;

import java.util.List;

public interface PollClassService {
    PollClassResponseDTO createPoll(PollClassRequestDTO dto);
    PollClassResponseDTO getPoll(Long id);
    List<PollClassResponseDTO> getAllPolls();
    PollClassResponseDTO updatePoll(Long id, PollClassRequestDTO dto);
    void deletePoll(Long id);
    PollResultResponseDTO getPollResults(Long pollId); // Add this method
}