package com.example.closed_club.mapper;
import com.example.closed_club.dto.request.ClubCodeRequest;
import com.example.closed_club.dto.request.ClubCodeUpdateRequest;
import com.example.closed_club.dto.response.ClubCodeResponse;
import com.example.closed_club.dto.response.EntryResultResponse;
import com.example.closed_club.entity.ClubCode;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.ERROR)
public interface ClubCodeMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "isUsed", ignore = true)
    ClubCode toEntity(ClubCodeRequest request);

    @Mapping(target = "userId", source = "user.id")
    ClubCodeResponse toResponse(ClubCode clubCode);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    void updateEntity(ClubCodeUpdateRequest update, @MappingTarget ClubCode clubCode);

    @Mapping(target = "firstName", source = "user.firstName")
    @Mapping(target = "lastName", source = "user.lastName")
    EntryResultResponse toEntryResult(ClubCode entryCode);
}
