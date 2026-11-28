package com.example.closed_club.mapper;
import com.example.closed_club.dto.request.UserRequest;
import com.example.closed_club.dto.response.UserResponse;
import com.example.closed_club.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface UserMapper {

    @Mapping(target = "id", ignore = true)
    User toEntity(UserRequest request);

    UserResponse toResponse(User user);

    @Mapping(target = "id", ignore = true)
    void updateEntity(UserRequest request, @MappingTarget User user);
}
