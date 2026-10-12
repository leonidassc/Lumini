package com.example.lumini.reward.repositories;

import com.example.lumini.reward.entities.RewardEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RewardRepository extends JpaRepository<RewardEntity, Long> {

    Optional<RewardEntity> findByUserIdAndType(Long userId, String type);
}
