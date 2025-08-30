//package com.NewVoting.models;
//
//import jakarta.persistence.*;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
////import org.springframework.data.annotation.Id;
//
//import java.time.LocalDateTime;
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Entity
////@Table(name = "votes", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "poll_id"}))
//public class Vote {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "user_id", nullable = false)
//    private User voter;
//
//    @ManyToOne
//    @JoinColumn(name = "candidate_id", nullable = false)
//    private Candidate  candidate;
//
//    @ManyToOne
//    @JoinColumn(name = "poll_id", nullable = false)
//    private PollClass poll;
//
//    @Column(name = "created_at")
//    private LocalDateTime createdAt = LocalDateTime.now();
//
//    // Getters and Setters
//    public Long getId() { return id; }
//    public void setId(Long id) { this.id = id; }
//
//    public User getVoter() { return voter; }
//    public void setVoter(User voter) { this.voter = voter; }
//
//    public Candidate getCandidate() { return candidate; }
//    public void setCandidate(Candidate candidate) { this.candidate = candidate; }
//
//    public PollClass getPoll() { return poll; }
//    public void setPoll(PollClass poll) { this.poll = poll; }
//
//    public LocalDateTime getCreatedAt() { return createdAt; }
//    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
//}

//@Entity
//@Table(
//        name = "votes",
//        uniqueConstraints = @UniqueConstraint(
//                name = "uk_votes_user_poll",
//                columnNames = {"user_id", "poll_id"}
//        )
//)
//public class Vote {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @ManyToOne
//    @JoinColumn(name = "user_id", nullable = false)
//    private User voter;
//
//    @ManyToOne
//    @JoinColumn(name = "candidate_id", nullable = false)
//    private Candidate candidate;
//
//    @ManyToOne
//    @JoinColumn(name = "poll_id", nullable = false)
//    private PollClass poll;
//
//    @Column(name = "created_at")
//    private LocalDateTime createdAt = LocalDateTime.now();
//}
package com.NewVoting.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
        name = "votes",
        uniqueConstraints = @UniqueConstraint(
                name = "uk_votes_user_poll",
                columnNames = {"user_id", "poll_id"}
        )
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Vote {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User voter;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "candidate_id", nullable = false)
    private Candidate candidate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "poll_id", nullable = false)
    private PollClass poll;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}
