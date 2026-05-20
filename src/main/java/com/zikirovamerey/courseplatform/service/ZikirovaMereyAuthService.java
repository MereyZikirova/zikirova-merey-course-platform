package com.zikirovamerey.courseplatform.service;

import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.AuthResponse;
import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.LoginRequest;
import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.RegisterRequest;
import com.zikirovamerey.courseplatform.model.ZikirovaMereyRole;
import com.zikirovamerey.courseplatform.model.ZikirovaMereyUser;
import com.zikirovamerey.courseplatform.repository.ZikirovaMereyUserRepository;
import com.zikirovamerey.courseplatform.security.ZikirovaMereyJwtUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Сервис аутентификации.
 * - register: создает нового пользователя, шифрует пароль через BCrypt
 * - login: проверяет пароль, выдает JWT
 */
@Service
public class ZikirovaMereyAuthService {

    private static final Logger log = LoggerFactory.getLogger(ZikirovaMereyAuthService.class);

    private final ZikirovaMereyUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ZikirovaMereyJwtUtil jwtUtil;
    private final ZikirovaMereyNotificationService notificationService;

    public ZikirovaMereyAuthService(ZikirovaMereyUserRepository userRepository,
                                    PasswordEncoder passwordEncoder,
                                    ZikirovaMereyJwtUtil jwtUtil,
                                    ZikirovaMereyNotificationService notificationService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
        this.notificationService = notificationService;
    }

    public AuthResponse register(RegisterRequest req) {
        if (userRepository.existsByUsername(req.username())) {
            throw new RuntimeException("Username already taken");
        }
        if (userRepository.existsByEmail(req.email())) {
            throw new RuntimeException("Email already used");
        }
        ZikirovaMereyUser u = new ZikirovaMereyUser();
        u.setUsername(req.username());
        u.setEmail(req.email());
        u.setPassword(passwordEncoder.encode(req.password()));
        u.setFullName(req.fullName());
        u.setRole(req.role() != null ? req.role() : ZikirovaMereyRole.STUDENT);
        userRepository.save(u);
        log.info("Registered user: {} as {}", u.getUsername(), u.getRole());

        notificationService.sendWelcomeEmailAsync(u.getEmail(), u.getUsername());

        return new AuthResponse(jwtUtil.generate(u.getUsername()), u.getUsername(), u.getRole());
    }

    public AuthResponse login(LoginRequest req) {
        ZikirovaMereyUser u = userRepository.findByUsername(req.username())
                .orElseThrow(() -> new RuntimeException("Invalid credentials"));
        if (!passwordEncoder.matches(req.password(), u.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        log.info("Login: {}", u.getUsername());
        return new AuthResponse(jwtUtil.generate(u.getUsername()), u.getUsername(), u.getRole());
    }
}
