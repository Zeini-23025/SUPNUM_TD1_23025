package com.example.monitoring.dto;
import lombok.*;
import java.time.Instant;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ServerResponse {
    private Long id;
    private String name;
    private String ipAddress;
    private boolean running;
    private Instant createdAt;
    private Instant updatedAt;
}
