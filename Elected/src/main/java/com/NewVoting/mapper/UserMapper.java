package com.NewVoting.mapper;
import com.NewVoting.dtos.request.UserRegisterRequest;
import com.NewVoting.dtos.request.UserUpdateRequest;
import com.NewVoting.dtos.response.UserResponse;
import com.NewVoting.models.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse userToUserResponse(User user);

    @Mapping(target = "password", ignore = true)
    User userRegisterRequestToUser(UserRegisterRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    User userUpdateRequestToUser(UserUpdateRequest request);
}
