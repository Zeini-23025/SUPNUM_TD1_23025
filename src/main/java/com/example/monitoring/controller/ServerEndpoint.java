package com.example.monitoring.controller;

import com.example.monitoring.entity.ServerEntity;
import com.example.monitoring.service.ServerService;
import com.example.monitoring.soap.*;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

@Endpoint
@RequiredArgsConstructor
public class ServerEndpoint {

    private static final String NAMESPACE_URI = "http://example.com/monitoring";

    private final ServerService serverService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createServerRequest")
    @ResponsePayload
    public CreateServerResponse createServer(@RequestPayload CreateServerRequest request) {
        ServerEntity createdServer = serverService.createServer(request.getName(), request.getIpAddress());
        CreateServerResponse response = new CreateServerResponse();
        response.setId(createdServer.getId());
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "listServersRequest")
    @ResponsePayload
    public ListServersResponse listServers(@RequestPayload ListServersRequest request) {
        ListServersResponse response = new ListServersResponse();
        for (ServerEntity serverEntity : serverService.getAllServers()) {
            com.example.monitoring.soap.Server server = new com.example.monitoring.soap.Server();
            server.setId(serverEntity.getId());
            server.setName(serverEntity.getName());
            server.setIpAddress(serverEntity.getIpAddress());
            server.setRunning(serverEntity.isRunning());
            response.getServer().add(server);
        }
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "renameServerRequest")
    @ResponsePayload
    public RenameServerResponse renameServer(@RequestPayload RenameServerRequest request) {
        serverService.renameServer(request.getId(), request.getNewName());
        return new RenameServerResponse();
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "startServerRequest")
    @ResponsePayload
    public StartServerResponse startServer(@RequestPayload StartServerRequest request) {
        serverService.startServer(request.getId());
        return new StartServerResponse();
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "stopServerRequest")
    @ResponsePayload
    public StopServerResponse stopServer(@RequestPayload StopServerRequest request) {
        serverService.stopServer(request.getId());
        return new StopServerResponse();
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "deleteServerRequest")
    @ResponsePayload
    public DeleteServerResponse deleteServer(@RequestPayload DeleteServerRequest request) {
        serverService.deleteServer(request.getId());
        return new DeleteServerResponse();
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getStatusRequest")
    @ResponsePayload
    public GetStatusResponse getStatus(@RequestPayload GetStatusRequest request) {
        GetStatusResponse response = new GetStatusResponse();
        response.setRunning(serverService.getStatus(request.getId()));
        return response;
    }
}