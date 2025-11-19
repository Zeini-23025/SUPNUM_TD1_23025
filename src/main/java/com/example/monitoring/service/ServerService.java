package com.example.monitoring.service;
import com.example.monitoring.dto.*;
import java.util.List;

public interface ServerService {
    ServerResponse createServer(CreateServerRequest req);
    List<ServerResponse> listServers();
    ServerResponse renameServer(Long id, RenameServerRequest req);
    boolean getStatus(Long id);
    ServerResponse startServer(Long id);
    ServerResponse stopServer(Long id);
    void deleteServer(Long id);
}
