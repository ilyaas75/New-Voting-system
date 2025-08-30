//package com.NewVoting.mapper;
//
//import com.NewVoting.dtos.request.PollClassRequestDTO;
//import com.NewVoting.dtos.response.PollClassResponseDTO;
//import com.NewVoting.models.PollClass;
//import com.NewVoting.repository.UserRepository;
//import jakarta.persistence.Entity;
//import jakarta.persistence.Table;
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDateTime;
//
//@Component
//
//
//public class PollClassMapper {
//
//    @Autowired
//    private UserRepository userRepository;
//
//    public PollClass toEntity(PollClassRequestDTO dto) {
//        PollClass poll = new PollClass();
//        poll.setTitle(dto.getTitle());
//        poll.setDescription(dto.getDescription());
//        poll.setStatus(dto.getStatus());
//        poll.setCreatedAt(LocalDateTime.now());
//        userRepository.findById(dto.getCreatedById())
//                      .ifPresent(poll::setCreatedBy);
//        return poll;
//    }
//
//    public PollClassResponseDTO toDTO(PollClass entity) {
//        PollClassResponseDTO dto = new PollClassResponseDTO();
//        dto.setId(entity.getId());
//        dto.setTitle(entity.getTitle());
//        dto.setDescription(entity.getDescription());
//        dto.setStatus(entity.getStatus());
//        dto.setCreatedByName(entity.getCreatedBy().getName());
//        dto.setCreatedAt(entity.getCreatedAt());
//        return dto;
//    }
//
//
////    public PollClassResponseDTO toDTzO(PollClass entity) {
////        PollClassResponseDTO dto = new PollClassResponseDTO();
////        dto.setId(entity.getId());
////        dto.setTitle(entity.getTitle());
////        dto.setDescription(entity.getDescription());
////        dto.setStatus(entity.getStatus());
////
////        // Null-safe check for createdBy
////        if (entity.getCreatedBy() != null) {
////            dto.setCreatedByName(entity.getCreatedBy().getName());
////        } else {
////            dto.setCreatedByName("Unknown"); // or you can return null if preferred
////        }
////
////        dto.setCreatedAt(entity.getCreatedAt());
////        return dto;
////    }
//
//
//
//
//
//}
package com.NewVoting.mapper;

import com.NewVoting.dtos.request.PollClassRequestDTO;
import com.NewVoting.dtos.response.PollClassResponseDTO;
import com.NewVoting.models.PollClass;
import com.NewVoting.models.User;
import com.NewVoting.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class PollClassMapper {

    @Autowired
    private UserRepository userRepository;

    // Convert DTO to Entity
    public PollClass toEntity(PollClassRequestDTO dto) {
        PollClass poll = new PollClass();
        poll.setTitle(dto.getTitle());
        poll.setDescription(dto.getDescription());
        poll.setStatus(dto.getStatus());
        poll.setCreatedAt(LocalDateTime.now());

        // Throw if user not found
        User createdBy = userRepository.findById(dto.getCreatedById())
                .orElseThrow(() -> new RuntimeException("User not found with ID: " + dto.getCreatedById()));
        poll.setCreatedBy(createdBy);

        return poll;
    }

    // Convert Entity to DTO
    public PollClassResponseDTO toDTO(PollClass entity) {
        PollClassResponseDTO dto = new PollClassResponseDTO();
        dto.setId(entity.getId());
        dto.setTitle(entity.getTitle());
        dto.setDescription(entity.getDescription());
        dto.setStatus(entity.getStatus());

        // Null-safe name fetch
        if (entity.getCreatedBy() != null) {
            dto.setCreatedByName(entity.getCreatedBy().getName());
        } else {
            dto.setCreatedByName("Unknown");
        }

        dto.setCreatedAt(entity.getCreatedAt());
        return dto;
    }
}
