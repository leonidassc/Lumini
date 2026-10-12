package com.example.lumini.point.repositories;

import com.example.lumini.point.entities.PointEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PointRepository extends JpaRepository<PointEntity, Long> {

    Optional<PointEntity> findByUserId(Long userId);
}
