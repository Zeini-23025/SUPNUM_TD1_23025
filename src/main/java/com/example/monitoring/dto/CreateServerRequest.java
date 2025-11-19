package com.example.monitoring.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CreateServerRequest {
    @NotBlank
    private String name;
    @NotBlank
    private String ipAddress;
}
