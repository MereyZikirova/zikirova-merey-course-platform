package com.zikirovamerey.courseplatform.repository;

import com.zikirovamerey.courseplatform.model.ZikirovaMereyUser;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ZikirovaMereyUserRepository extends JpaRepository<ZikirovaMereyUser, Long> {
    Optional<ZikirovaMereyUser> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}
