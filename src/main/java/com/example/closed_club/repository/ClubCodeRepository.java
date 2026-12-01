package com.example.closed_club.repository;
import com.example.closed_club.entity.ClubCode;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ClubCodeRepository extends JpaRepository<ClubCode, UUID> {

    List<ClubCode> findAllByUserId(Long userId);
    boolean existsByUserId(Long userId);
}
