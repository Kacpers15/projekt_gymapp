package org.example.projekt_gymapp.dto;

import org.example.projekt_gymapp.model.enums.PaymentMethod;
import org.example.projekt_gymapp.model.enums.PaymentStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentResponse(
        Long id,
        Long membershipId,
        Long userId,
        String memberName,
        String planName,
        BigDecimal amount,
        PaymentMethod method,
        PaymentStatus status,
        LocalDateTime paidAt
) {
}
