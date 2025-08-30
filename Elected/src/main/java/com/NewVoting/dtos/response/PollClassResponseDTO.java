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



public class PollClassResponseDTO {
    private Long id;
    private String title;
    private String description;
    private String status;
    private String createdByName;
    private LocalDateTime createdAt;
}
