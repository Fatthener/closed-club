package com.example.closed_club.dto.response;

import java.util.UUID;

public record ClubCodeResponse(
        UUID id,
        Long userId,
        Boolean isUsed
) {}
