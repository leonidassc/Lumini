package com.example.lumini.point.repositories;

import com.example.lumini.point.entities.RewardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RewardRepository extends JpaRepository<RewardEntity, Long> {

    Optional<RewardEntity> findByUserIdAndType(Long userId, String type);
}
