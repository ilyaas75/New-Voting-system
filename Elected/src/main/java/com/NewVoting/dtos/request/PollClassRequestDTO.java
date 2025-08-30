package com.NewVoting.dtos.request;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor


public class PollClassRequestDTO {
    private String title;
    private String description;
    private String status;
    private Long createdById;
}
