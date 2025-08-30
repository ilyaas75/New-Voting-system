package com.NewVoting.dtos.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class VoteRequestDTO {
    private Long userId;
    private Long candidateId;
    private Long pollId;
}
