package com.example.closed_club.controller;
import com.example.closed_club.dto.request.ClubCodeRequest;
import com.example.closed_club.dto.request.ClubCodeUpdateRequest;
import com.example.closed_club.dto.response.ClubCodeResponse;
import com.example.closed_club.dto.response.EntryResultResponse;
import com.example.closed_club.service.ClubCodeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/codes")
@RequiredArgsConstructor
public class ClubCodeController {

    private final ClubCodeService clubCodeService;

    @PostMapping
    public ResponseEntity<ClubCodeResponse> create(@Valid @RequestBody ClubCodeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clubCodeService.create(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClubCodeResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(clubCodeService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<ClubCodeResponse>> getAll() {
        return ResponseEntity.ok(clubCodeService.getAll());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ClubCodeResponse>> getAllByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(clubCodeService.getAllByUser(userId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClubCodeResponse> update(@PathVariable UUID id, @Valid @RequestBody ClubCodeUpdateRequest updateRequest) {
        return ResponseEntity.ok(clubCodeService.update(id, updateRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        clubCodeService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/entry")
    public ResponseEntity<EntryResultResponse> entry(@PathVariable UUID id) {
        return ResponseEntity.ok(clubCodeService.entry(id));
    }
}
