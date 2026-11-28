package com.example.closed_club.controller;
import com.example.closed_club.dto.request.ClubCodeRequest;
import com.example.closed_club.dto.request.ClubCodeUpdateRequest;
import com.example.closed_club.dto.response.ClubCodeResponse;
import com.example.closed_club.dto.response.EntryResultResponse;
import com.example.closed_club.service.ClubCodeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/codes")
@RequiredArgsConstructor
public class ClubCodeController {

    private final ClubCodeService clubCodeService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ClubCodeResponse create(@Valid @RequestBody ClubCodeRequest request) {
        return clubCodeService.create(request);
    }

    @GetMapping("/{id}")
    public ClubCodeResponse getById(@PathVariable UUID id) {
        return clubCodeService.getById(id);
    }

    @GetMapping
    public List<ClubCodeResponse> getAll() {
        return clubCodeService.getAll();
    }

    @GetMapping("/user/{userId}")
    public List<ClubCodeResponse> getAllByUser(@PathVariable Long userId) {
        return clubCodeService.getAllByUser(userId);
    }

    @PutMapping("/{id}")
    public ClubCodeResponse update(@PathVariable UUID id, @Valid @RequestBody ClubCodeUpdateRequest updateRequest) {
        return clubCodeService.update(id, updateRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        clubCodeService.delete(id);
    }

    @PostMapping("/{id}/entry")
    public EntryResultResponse entry(@PathVariable UUID id) {
        return clubCodeService.entry(id);
    }
}
