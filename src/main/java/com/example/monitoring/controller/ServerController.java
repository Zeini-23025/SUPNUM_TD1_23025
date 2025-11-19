package com.example.monitoring.controller;

import com.example.monitoring.dto.*;
import com.example.monitoring.service.ServerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/servers")
@RequiredArgsConstructor
public class ServerController {

    private final ServerService service;

    @PostMapping
    public ResponseEntity<ServerResponse> create(@Valid @RequestBody CreateServerRequest req){
        ServerResponse r = service.createServer(req);
        return ResponseEntity.created(URI.create("/api/servers/" + r.getId())).body(r);
    }

    @GetMapping
    public List<ServerResponse> list(){ return service.listServers(); }

    @PatchMapping("/{id}/rename")
    public ServerResponse rename(@PathVariable Long id, @Valid @RequestBody RenameServerRequest req){
        return service.renameServer(id, req);
    }

    @GetMapping("/{id}/status")
    public boolean status(@PathVariable Long id){ return service.getStatus(id); }

    @PostMapping("/{id}/start")
    public ServerResponse start(@PathVariable Long id){ return service.startServer(id); }

    @PostMapping("/{id}/stop")
    public ServerResponse stop(@PathVariable Long id){ return service.stopServer(id); }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        service.deleteServer(id);
        return ResponseEntity.noContent().build();
    }
}
