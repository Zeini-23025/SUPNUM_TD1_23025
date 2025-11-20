package com.example.monitoring.service;

import com.example.monitoring.entity.ServerEntity;
import java.util.List;

public interface ServerService {
    ServerEntity createServer(String name, String ipAddress);
    List<ServerEntity> getAllServers();
    ServerEntity renameServer(Long id, String newName);
    boolean getStatus(Long id);
    ServerEntity startServer(Long id);
    ServerEntity stopServer(Long id);
    void deleteServer(Long id);
}