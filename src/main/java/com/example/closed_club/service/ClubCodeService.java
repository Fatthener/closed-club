package com.example.closed_club.service;
import com.example.closed_club.dto.request.ClubCodeRequest;
import com.example.closed_club.dto.request.ClubCodeUpdateRequest;
import com.example.closed_club.dto.response.ClubCodeResponse;
import com.example.closed_club.dto.response.EntryResultResponse;
import com.example.closed_club.entity.ClubCode;
import com.example.closed_club.entity.User;
import com.example.closed_club.exception.NotFoundCodeException;
import com.example.closed_club.exception.NotFoundUserException;
import com.example.closed_club.exception.UserUsedCodeException;
import com.example.closed_club.mapper.ClubCodeMapper;
import com.example.closed_club.repository.ClubCodeRepository;
import com.example.closed_club.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClubCodeService {

    private final ClubCodeRepository clubCodeRepository;
    private final ClubCodeMapper clubCodeMapper;
    private final UserRepository userRepository;

    @Transactional
    public ClubCodeResponse create(ClubCodeRequest request) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new NotFoundUserException("Пользователь с id = " + request.userId() + " не найден"));
        ClubCode clubCode = clubCodeMapper.toEntity(request);
        clubCode.setUser(user);
        ClubCode saved = clubCodeRepository.save(clubCode);
        return clubCodeMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public ClubCodeResponse getById(UUID id) {
        ClubCode clubCode = clubCodeRepository.findById(id)
                .orElseThrow(() -> new NotFoundCodeException("Код с id = " + id + " не найден"));
        return clubCodeMapper.toResponse(clubCode);
    }

    @Transactional(readOnly = true)
    public List<ClubCodeResponse> getAll() {
        return clubCodeRepository.findAll()
                .stream()
                .map(clubCodeMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ClubCodeResponse> getAllByUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new NotFoundUserException("Пользователь с id = " + userId + " не найден");
        }
        return clubCodeRepository.findAllByUserId(userId)
                .stream()
                .map(clubCodeMapper::toResponse)
                .toList();
    }

    @Transactional
    public ClubCodeResponse update(UUID id, ClubCodeUpdateRequest updateRequest) {
        ClubCode clubCode = clubCodeRepository.findById(id)
                .orElseThrow(() -> new NotFoundCodeException("Код с id = " + id + " не найден"));
        clubCodeMapper.updateEntity(updateRequest, clubCode);
        return clubCodeMapper.toResponse(clubCode);
    }

    @Transactional
    public void delete(UUID id) {
        if (!clubCodeRepository.existsById(id)) {
            throw new NotFoundCodeException("Код с id = " + id + " не найден");
        }
        clubCodeRepository.deleteById(id);
    }

    @Transactional
    public EntryResultResponse entry(UUID id) {
        ClubCode clubCode = clubCodeRepository.findById(id)
                .orElseThrow(() -> new NotFoundCodeException("Код с id = " + id + " не найден"));
        if (clubCode.getIsUsed()) {
            throw new UserUsedCodeException("Код с id = " + id + " уже использован");
        }
        clubCode.setIsUsed(true);
        ClubCode newClubCode = new ClubCode();
        newClubCode.setUser(clubCode.getUser());
        clubCodeRepository.save(newClubCode);
        return clubCodeMapper.toEntryResult(newClubCode);
    }
}
