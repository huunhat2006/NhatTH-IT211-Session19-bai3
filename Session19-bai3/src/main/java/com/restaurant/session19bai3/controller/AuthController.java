package com.restaurant.session19bai3.controller;

import com.restaurant.session19bai3.service.RefreshTokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final RefreshTokenService refreshTokenService;

    @PostMapping("/logout")
    public String logout(
            @RequestParam Long userId,
            @RequestParam String deviceId
    ) {

        refreshTokenService.logoutCurrentDevice(
                userId,
                deviceId
        );

        return "Dang xuat thanh cong";
    }

    @PostMapping("/logoutAllDevices")
    public String logoutAllDevices(
            @RequestParam Long userId
    ) {

        refreshTokenService.logoutAllDevices(
                userId
        );

        return "Da dang xuat tat ca thiet bi";
    }
}