package org.example.projekt_gymapp.service;

import org.example.projekt_gymapp.dto.CheckInRequest;
import org.example.projekt_gymapp.dto.CheckInResponse;
import org.example.projekt_gymapp.dto.DtoMapper;
import org.example.projekt_gymapp.exception.BusinessException;
import org.example.projekt_gymapp.exception.NotFoundException;
import org.example.projekt_gymapp.model.CheckIn;
import org.example.projekt_gymapp.model.Membership;
import org.example.projekt_gymapp.model.User;
import org.example.projekt_gymapp.repository.CheckInRepository;
import org.example.projekt_gymapp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Clock;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CheckInService {

    private final CheckInRepository checkInRepository;
    private final UserRepository userRepository;
    private final MembershipService membershipService;
    private final Clock clock;

    /** Rejestracja wejścia na recepcji: sprawdza karnet i zużywa jedno wejście (dla karnetów z limitem). */
    @Transactional
    public CheckInResponse checkIn(CheckInRequest req) {
        User member = findMember(req);
        if (!member.isActive()) {
            throw new BusinessException("Konto klubowicza jest zablokowane");
        }
        if (checkInRepository.findFirstByMemberIdAndCheckOutTimeIsNull(member.getId()).isPresent()) {
            throw new BusinessException(member.getFullName() + " jest już na siłowni (brak zarejestrowanego wyjścia)");
        }
        Membership membership = membershipService.findValidMembership(member.getId(), false)
                .orElseThrow(() -> new BusinessException(member.getFullName() + " nie ma ważnego karnetu"));
        if (membership.getRemainingEntries() != null) {
            membership.setRemainingEntries(membership.getRemainingEntries() - 1);
        }
        CheckIn checkIn = CheckIn.builder()
                .member(member)
                .membership(membership)
                .checkInTime(LocalDateTime.now(clock))
                .build();
        return DtoMapper.toResponse(checkInRepository.save(checkIn));
    }

    @Transactional
    public CheckInResponse checkOut(Long checkInId) {
        CheckIn checkIn = checkInRepository.findById(checkInId)
                .orElseThrow(() -> NotFoundException.of("Wejście", checkInId));
        if (checkIn.getCheckOutTime() != null) {
            throw new BusinessException("Wyjście zostało już zarejestrowane");
        }
        checkIn.setCheckOutTime(LocalDateTime.now(clock));
        return DtoMapper.toResponse(checkIn);
    }

    @Transactional(readOnly = true)
    public List<CheckInResponse> findRecent() {
        return checkInRepository.findTop100ByOrderByCheckInTimeDesc().stream().map(DtoMapper::toResponse).toList();
    }

    @Transactional(readOnly = true)
    public List<CheckInResponse> findForUser(Long userId) {
        return checkInRepository.findAllByMemberIdOrderByCheckInTimeDesc(userId).stream()
                .map(DtoMapper::toResponse).toList();
    }

    private User findMember(CheckInRequest req) {
        if (req.userId() != null) {
            return userRepository.findById(req.userId())
                    .orElseThrow(() -> NotFoundException.of("Użytkownik", req.userId()));
        }
        if (req.email() != null && !req.email().isBlank()) {
            return userRepository.findByEmailIgnoreCase(req.email().trim())
                    .orElseThrow(() -> new NotFoundException("Brak użytkownika z adresem " + req.email()));
        }
        throw new BusinessException(HttpStatus.BAD_REQUEST, "Podaj userId albo email klubowicza");
    }
}
