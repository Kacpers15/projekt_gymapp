package org.example.projekt_gymapp.service;

import org.example.projekt_gymapp.dto.StatsResponse;
import org.example.projekt_gymapp.model.enums.ClassStatus;
import org.example.projekt_gymapp.model.enums.MembershipStatus;
import org.example.projekt_gymapp.model.enums.PaymentStatus;
import org.example.projekt_gymapp.model.enums.Role;
import org.example.projekt_gymapp.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class StatsService {

    private final UserRepository userRepository;
    private final MembershipRepository membershipRepository;
    private final GymClassRepository classRepository;
    private final CheckInRepository checkInRepository;
    private final PaymentRepository paymentRepository;
    private final Clock clock;

    @Transactional(readOnly = true)
    public StatsResponse getStats() {
        LocalDateTime now = LocalDateTime.now(clock);
        LocalDate today = now.toLocalDate();
        return new StatsResponse(
                userRepository.countByRoleAndActiveTrue(Role.MEMBER),
                userRepository.countByRoleAndActiveTrue(Role.TRAINER),
                membershipRepository.countByStatus(MembershipStatus.ACTIVE),
                classRepository.countByStatusAndStartTimeAfter(ClassStatus.SCHEDULED, now),
                checkInRepository.countByCheckInTimeAfter(today.atStartOfDay()),
                checkInRepository.countByCheckOutTimeIsNull(),
                paymentRepository.sumAmountSince(PaymentStatus.COMPLETED, today.withDayOfMonth(1).atStartOfDay())
        );
    }
}
