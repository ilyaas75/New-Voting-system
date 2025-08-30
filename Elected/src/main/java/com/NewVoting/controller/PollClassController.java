//package com.NewVoting.controller;
//
//import com.NewVoting.dtos.request.PollClassRequestDTO;
//import com.NewVoting.dtos.response.PollClassResponseDTO;
//import com.NewVoting.dtos.response.PollResultResponseDTO;
//import com.NewVoting.services.PollClassService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//@CrossOrigin
//@RestController
//@RequestMapping("/api/polls")
//public class PollClassController {
//
//    @Autowired
//    private PollClassService pollService;
//
//    @PostMapping
//    public ResponseEntity<PollClassResponseDTO> createPoll(@RequestBody PollClassRequestDTO dto) {
//        return ResponseEntity.ok(pollService.createPoll(dto));
//    }
//
//    @GetMapping("/{id}")
//    public ResponseEntity<PollClassResponseDTO> getPoll(@PathVariable Long id) {
//        return ResponseEntity.ok(pollService.getPoll(id));
//    }
//
//    @GetMapping
//    public ResponseEntity<List<PollClassResponseDTO>> getAllPolls() {
//        return ResponseEntity.ok(pollService.getAllPolls());
//    }
//
//
//    @PutMapping("/{id}")
//    public ResponseEntity<PollClassResponseDTO> updatePoll(
//            @PathVariable Long id, @RequestBody PollClassRequestDTO dto) {
//        return ResponseEntity.ok(pollService.updatePoll(id, dto));
//    }
//
//    @DeleteMapping("/{id}")
//    public ResponseEntity<Void> deletePoll(@PathVariable Long id) {
//        pollService.deletePoll(id);
//        return ResponseEntity.noContent().build();
//    }
//
//    @GetMapping("/{id}/results")
//    public ResponseEntity<PollResultResponseDTO> getPollResults(@PathVariable Long id) {
//        return ResponseEntity.ok(pollService.getPollResults(id));
//    }
//
//}
package com.NewVoting.controller;

import com.NewVoting.dtos.request.PollClassRequestDTO;
import com.NewVoting.dtos.response.PollClassResponseDTO;
import com.NewVoting.dtos.response.PollResultResponseDTO;
import com.NewVoting.services.PollClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/polls")
public class PollClassController {

    @Autowired
    private PollClassService pollService;

    @PostMapping
    public ResponseEntity<PollClassResponseDTO> createPoll(@RequestBody PollClassRequestDTO dto) {
        return new ResponseEntity<>(pollService.createPoll(dto), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PollClassResponseDTO> getPoll(@PathVariable Long id) {
        return ResponseEntity.ok(pollService.getPoll(id));
    }

    @GetMapping
    public ResponseEntity<List<PollClassResponseDTO>> getAllPolls() {
        return ResponseEntity.ok(pollService.getAllPolls());
    }

    @PutMapping("/{id}")
    public ResponseEntity<PollClassResponseDTO> updatePoll(
            @PathVariable Long id, @RequestBody PollClassRequestDTO dto) {
        return ResponseEntity.ok(pollService.updatePoll(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePoll(@PathVariable Long id) {
        pollService.deletePoll(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/results")
    public ResponseEntity<PollResultResponseDTO> getPollResults(@PathVariable Long id) {
        return ResponseEntity.ok(pollService.getPollResults(id));
    }
}