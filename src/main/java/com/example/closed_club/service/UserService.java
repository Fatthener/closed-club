package com.example.closed_club.service;
import com.example.closed_club.dto.request.UserRequest;
import com.example.closed_club.dto.response.UserResponse;
import com.example.closed_club.entity.User;
import com.example.closed_club.exception.UserHasCodesException;
import com.example.closed_club.exception.NotFoundUserException;
import com.example.closed_club.mapper.UserMapper;
import com.example.closed_club.repository.ClubCodeRepository;
import com.example.closed_club.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final ClubCodeRepository clubCodeRepository;

    @Transactional
    public UserResponse create(UserRequest request) {
        User user = userMapper.toEntity(request);
        User saved = userRepository.save(user);
        return userMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public UserResponse getById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundUserException("Пользователь с id = " + id + " не найден"));
        return userMapper.toResponse(user);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getAll() {
        return userRepository.findAll().stream()
                .map(userMapper::toResponse)
                .toList();
    }

    @Transactional
    public UserResponse update(Long id, UserRequest request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundUserException("Пользователь с id = " + id + " не найден"));
        userMapper.updateEntity(request, user);
        return userMapper.toResponse(user);
    }

    @Transactional
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new NotFoundUserException("Пользователь с id = " + id + " не найден");
        }
        if (clubCodeRepository.existsByUserId(id)) {
            throw new UserHasCodesException("Нельзя удалить пользователя с id = " + id + ": у него есть коды");
        }
        userRepository.deleteById(id);
    }
}
