//package com.NewVoting.controller;
//
//import com.NewVoting.dtos.request.VoteRequestDTO;
//import com.NewVoting.dtos.response.VoteResponseDTO;
//import com.NewVoting.services.VoteService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/votes")
//public class VoteController {
//
//    @Autowired
//    private VoteService voteService;
//
//    @PostMapping
//    public ResponseEntity<VoteResponseDTO> castVote(@RequestBody VoteRequestDTO dto) {
//        return ResponseEntity.ok(voteService.createVote(dto));
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<VoteResponseDTO> getVote(@PathVariable Long id) {
//        return ResponseEntity.ok(voteService.getVote(id));
//    }
//
//    @GetMapping("/poll/{pollId}")
//    public ResponseEntity<List<VoteResponseDTO>> getVotesByPoll(@PathVariable Long pollId) {
//        return ResponseEntity.ok(voteService.getVotesByPollId(pollId));
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deleteVote(@PathVariable Long id) {
//        voteService.deleteVote(id);
//        return ResponseEntity.noContent().build();
//    }
//}
package com.NewVoting.controller;

import com.NewVoting.dtos.request.VoteRequestDTO;
import com.NewVoting.dtos.response.VoteResponseDTO;
import com.NewVoting.services.VoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/votes")
public class VoteController {

    @Autowired
    private VoteService voteService;

    @PostMapping
    public ResponseEntity<VoteResponseDTO> castVote(@RequestBody VoteRequestDTO dto) {
        return ResponseEntity.ok(voteService.createVote(dto));
    }

//    @PutMapping("/{id}")
//    public ResponseEntity<VoteResponseDTO> updateVote(@PathVariable Long id, @RequestBody VoteRequestDTO dto) {
//        return ResponseEntity.ok(voteService.updateVote(id, dto));
//    }

    @GetMapping("/{id}")
    public ResponseEntity<VoteResponseDTO> getVote(@PathVariable Long id) {
        return ResponseEntity.ok(voteService.getVote(id));
    }

    @GetMapping("/poll/{pollId}")
    public ResponseEntity<List<VoteResponseDTO>> getVotesByPoll(@PathVariable Long pollId) {
        return ResponseEntity.ok(voteService.getVotesByPollId(pollId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVote(@PathVariable Long id) {
        voteService.deleteVote(id);
        return ResponseEntity.noContent().build();
    }
}
