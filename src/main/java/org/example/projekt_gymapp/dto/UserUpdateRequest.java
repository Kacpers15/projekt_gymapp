package org.example.projekt_gymapp.dto;

import org.example.projekt_gymapp.model.enums.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

/** Edycja użytkownika przez administratora. Puste hasło = bez zmiany. */
public record UserUpdateRequest(
        @NotBlank @Size(max = 50) String firstName,
        @NotBlank @Size(max = 50) String lastName,
        @Size(max = 20) String phoneNumber,
        @Past LocalDate dateOfBirth,
        @NotNull Role role,
        boolean active,
        @Size(min = 6, max = 100, message = "Hasło musi mieć od 6 do 100 znaków") String newPassword
) {
}
