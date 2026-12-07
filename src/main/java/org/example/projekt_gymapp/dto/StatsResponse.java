package org.example.projekt_gymapp.dto;

import java.math.BigDecimal;

public record StatsResponse(
        long activeMembers,
        long activeTrainers,
        long activeMemberships,
        long upcomingClasses,
        long checkInsToday,
        long currentlyInGym,
        BigDecimal revenueThisMonth
) {
}
