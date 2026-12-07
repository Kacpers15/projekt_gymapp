package org.example.projekt_gymapp.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record GymClassRequest(
        @NotBlank @Size(max = 100) String name,
        @Size(max = 500) String description,
        Long trainerId,
        @NotNull LocalDateTime startTime,
        @NotNull LocalDateTime endTime,
        @NotNull @Min(1) @Max(500) Integer capacity,
        @Size(max = 50) String room
) {
}
