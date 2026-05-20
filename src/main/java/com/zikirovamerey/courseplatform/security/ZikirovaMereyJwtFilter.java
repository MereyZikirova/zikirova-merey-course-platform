package com.zikirovamerey.courseplatform.security;

import com.zikirovamerey.courseplatform.model.ZikirovaMereyUser;
import com.zikirovamerey.courseplatform.repository.ZikirovaMereyUserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * Фильтр, который проверяет JWT-токен на каждом запросе.
 * Если токен валиден — ставит пользователя в SecurityContext.
 */
@Component
public class ZikirovaMereyJwtFilter extends OncePerRequestFilter {

    private final ZikirovaMereyJwtUtil jwtUtil;
    private final ZikirovaMereyUserRepository userRepository;

    public ZikirovaMereyJwtFilter(ZikirovaMereyJwtUtil jwtUtil, ZikirovaMereyUserRepository userRepository) {
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
            throws ServletException, IOException {

        String header = req.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            if (jwtUtil.isValid(token)) {
                String username = jwtUtil.getUsername(token);
                Optional<ZikirovaMereyUser> user = userRepository.findByUsername(username);
                if (user.isPresent() && SecurityContextHolder.getContext().getAuthentication() == null) {
                    var auth = new UsernamePasswordAuthenticationToken(
                            user.get(),
                            null,
                            List.of(new SimpleGrantedAuthority("ROLE_" + user.get().getRole().name()))
                    );
                    SecurityContextHolder.getContext().setAuthentication(auth);
                }
            }
        }
        chain.doFilter(req, res);
    }
}
