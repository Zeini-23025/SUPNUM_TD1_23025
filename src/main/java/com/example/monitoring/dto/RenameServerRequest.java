package com.example.monitoring.dto;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class RenameServerRequest {
    @NotBlank
    private String newName;
}
