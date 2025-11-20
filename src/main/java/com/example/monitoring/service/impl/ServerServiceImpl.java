package com.example.monitoring.service.impl;

import com.example.monitoring.entity.ServerEntity;
import com.example.monitoring.repository.ServerRepository;
import com.example.monitoring.service.ServerService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ServerServiceImpl implements ServerService {

    private final ServerRepository repo;

    @Override
    public ServerEntity createServer(String name, String ipAddress) {
        repo.findByName(name).ifPresent(s -> { throw new IllegalArgumentException("Name exists"); });
        ServerEntity e = ServerEntity.builder()
                .name(name)
                .ipAddress(ipAddress)
                .running(false)
                .createdAt(Instant.now())
                .build();
        return repo.save(e);
    }

    @Override
    public List<ServerEntity> getAllServers() {
        return repo.findAll();
    }

    @Override
    public ServerEntity renameServer(Long id, String newName) {
        ServerEntity e = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found"));
        repo.findByName(newName).filter(s -> !s.getId().equals(id)).ifPresent(s -> { throw new IllegalArgumentException("Name used"); });
        e.setName(newName);
        e.setUpdatedAt(Instant.now());
        return repo.save(e);
    }

    @Override
    public boolean getStatus(Long id) {
        return repo.findById(id).map(ServerEntity::isRunning).orElseThrow(() -> new IllegalArgumentException("Not found"));
    }

    @Override
    public ServerEntity startServer(Long id) {
        ServerEntity e = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found"));
        if(!e.isRunning()){
            e.setRunning(true);
            e.setUpdatedAt(Instant.now());
            repo.save(e);
        }
        return e;
    }

    @Override
    public ServerEntity stopServer(Long id) {
        ServerEntity e = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found"));
        if(e.isRunning()){
            e.setRunning(false);
            e.setUpdatedAt(Instant.now());
            repo.save(e);
        }
        return e;
    }

    @Override
    public void deleteServer(Long id) {
        ServerEntity e = repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Not found"));
        if(e.isRunning()) throw new IllegalStateException("Cannot delete running server");
        repo.delete(e);
    }
}