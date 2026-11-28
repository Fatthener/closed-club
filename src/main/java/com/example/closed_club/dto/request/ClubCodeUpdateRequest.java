package com.example.closed_club.dto.request;
import jakarta.validation.constraints.NotNull;

public record ClubCodeUpdateRequest(
        @NotNull Boolean isUsed
) {}
