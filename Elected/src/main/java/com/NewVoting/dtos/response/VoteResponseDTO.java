package com.NewVoting.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class VoteResponseDTO {
    private Long id;
    private String voterName;
    private String candidateName;
    private String pollTitle;
    private LocalDateTime createdAt;
}
