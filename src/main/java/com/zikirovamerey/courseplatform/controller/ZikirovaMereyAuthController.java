package com.zikirovamerey.courseplatform.controller;

import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.AuthResponse;
import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.LoginRequest;
import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.RegisterRequest;
import com.zikirovamerey.courseplatform.service.ZikirovaMereyAuthService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class ZikirovaMereyAuthController {

    private final ZikirovaMereyAuthService authService;

    public ZikirovaMereyAuthController(ZikirovaMereyAuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public AuthResponse register(@Valid @RequestBody RegisterRequest req) {
        return authService.register(req);
    }

    @PostMapping("/login")
    public AuthResponse login(@Valid @RequestBody LoginRequest req) {
        return authService.login(req);
    }
}
