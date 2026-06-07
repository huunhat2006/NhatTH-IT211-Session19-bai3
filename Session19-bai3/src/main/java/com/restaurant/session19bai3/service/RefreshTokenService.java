package com.restaurant.session19bai3.service;

import com.restaurant.session19bai3.entity.RefreshToken;
import com.restaurant.session19bai3.repository.RefreshTokenRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    private final RefreshTokenRepository refreshTokenRepository;

    public RefreshToken createRefreshToken(
            Long userId,
            String deviceId
    ) {

        if (deviceId == null || deviceId.isBlank()) {
            deviceId = UUID.randomUUID().toString();
        }

        RefreshToken refreshToken =
                RefreshToken.builder()
                        .userId(userId)
                        .token(UUID.randomUUID().toString())
                        .deviceId(deviceId)
                        .expiryDate(
                                Instant.now()
                                        .plus(7, ChronoUnit.DAYS)
                        )
                        .build();

        return refreshTokenRepository.save(refreshToken);
    }

    @Transactional
    public void logoutCurrentDevice(
            Long userId,
            String deviceId
    ) {

        refreshTokenRepository
                .deleteByUserIdAndDeviceId(
                        userId,
                        deviceId
                );

        System.out.println(
                "Da dang xuat thiet bi hien tai"
        );
    }

    @Transactional
    public void logoutAllDevices(Long userId) {

        refreshTokenRepository
                .deleteByUserId(userId);

        System.out.println(
                "Da dang xuat tat ca thiet bi"
        );
    }

    public void cleanExpiredTokens() {

        refreshTokenRepository
                .deleteByExpiryDateBefore(
                        Instant.now()
                );

        System.out.println(
                "Da xoa refresh token het han"
        );
    }
}