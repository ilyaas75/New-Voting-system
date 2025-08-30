package com.NewVoting.dtos.response;

import lombok.*;

import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PollResultResponseDTO {
    private Long pollId;
    private String pollTitle;
    private Map<String, Long> candidateVotes;
    private Long totalVotes;
    private String winner;

}