package com.example.monitoring.repository;

import com.example.monitoring.entity.ServerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ServerRepository extends JpaRepository<ServerEntity, Long> {
    Optional<ServerEntity> findByName(String name);
}
