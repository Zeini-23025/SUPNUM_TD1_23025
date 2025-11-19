package com.example.monitoring.service.impl;

import com.example.monitoring.dto.*;
import com.example.monitoring.entity.ServerEntity;
import com.example.monitoring.repository.ServerRepository;
import com.example.monitoring.service.ServerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ServerServiceImpl implements ServerService {

    private final ServerRepository repo;

    private ServerResponse toDto(ServerEntity e){
        return ServerResponse.builder()
                .id(e.getId())
                .name(e.getName())
                .ipAddress(e.getIpAddress())
                .running(e.isRunning())
                .createdAt(e.getCreatedAt())
                .updatedAt(e.getUpdatedAt())
                .build();
    }

    @Override
    public ServerResponse createServer(CreateServerRequest req) {
        repo.findByName(req.getName()).ifPresent(s -> { throw new IllegalArgumentException("Name exists"); });
        ServerEntity e = ServerEntity.builder()
                .name(req.getName())
                .ipAddress(req.getIpAddress())
                .running(false)
                .createdAt(Instant.now())
                .build();
        repo.save(e);
        return toDto(e);
    }

    @Override
    public List<ServerResponse> listServers() {
        return repo.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    @Override
    public ServerResponse renameServer(Long id, RenameServerRequest req) {
        ServerEntity e = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found"));
        repo.findByName(req.getNewName()).filter(s -> !s.getId().equals(id)).ifPresent(s -> { throw new IllegalArgumentException("Name used"); });
        e.setName(req.getNewName());
        e.setUpdatedAt(Instant.now());
        repo.save(e);
        return toDto(e);
    }

    @Override
    public boolean getStatus(Long id) {
        return repo.findById(id).map(ServerEntity::isRunning).orElseThrow(() -> new IllegalArgumentException("Not found"));
    }

    @Override
    public ServerResponse startServer(Long id) {
        ServerEntity e = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found"));
        if(!e.isRunning()){
            e.setRunning(true);
            e.setUpdatedAt(Instant.now());
            repo.save(e);
        }
        return toDto(e);
    }

    @Override
    public ServerResponse stopServer(Long id) {
        ServerEntity e = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found"));
        if(e.isRunning()){
            e.setRunning(false);
            e.setUpdatedAt(Instant.now());
            repo.save(e);
        }
        return toDto(e);
    }

    @Override
    public void deleteServer(Long id) {
        ServerEntity e = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found"));
        if(e.isRunning()) throw new IllegalStateException("Cannot delete running server");
        repo.delete(e);
    }
}
