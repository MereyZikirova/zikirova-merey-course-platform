package com.zikirovamerey.courseplatform.service;

import com.zikirovamerey.courseplatform.model.*;
import com.zikirovamerey.courseplatform.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Seeder — заполняет БД базовыми данными при старте.
 * Запускается только если в БД ещё нет пользователей (идемпотентно).
 *
 * После запуска можно сразу логиниться:
 *   admin / admin123       (роль ADMIN)
 *   instructor / instr123  (роль INSTRUCTOR)
 *   student / student123   (роль STUDENT)
 */
@Component
public class ZikirovaMereyDataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(ZikirovaMereyDataSeeder.class);

    private final ZikirovaMereyUserRepository userRepo;
    private final ZikirovaMereyCategoryRepository categoryRepo;
    private final ZikirovaMereyCourseRepository courseRepo;
    private final ZikirovaMereyLessonRepository lessonRepo;
    private final ZikirovaMereyEnrollmentRepository enrollmentRepo;
    private final PasswordEncoder passwordEncoder;

    public ZikirovaMereyDataSeeder(ZikirovaMereyUserRepository userRepo,
                                   ZikirovaMereyCategoryRepository categoryRepo,
                                   ZikirovaMereyCourseRepository courseRepo,
                                   ZikirovaMereyLessonRepository lessonRepo,
                                   ZikirovaMereyEnrollmentRepository enrollmentRepo,
                                   PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.categoryRepo = categoryRepo;
        this.courseRepo = courseRepo;
        this.lessonRepo = lessonRepo;
        this.enrollmentRepo = enrollmentRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepo.count() > 0) {
            log.info("[SEEDER] DB already has data, skipping seed");
            return;
        }

        log.info("[SEEDER] Seeding initial data...");

        // ===== USERS =====
        ZikirovaMereyUser admin = createUser("admin", "admin@zm.kz", "admin123", "Admin User", ZikirovaMereyRole.ADMIN);
        ZikirovaMereyUser instructor = createUser("instructor", "instr@zm.kz", "instr123", "John Instructor", ZikirovaMereyRole.INSTRUCTOR);
        ZikirovaMereyUser instructor2 = createUser("instructor2", "instr2@zm.kz", "instr123", "Mary Teacher", ZikirovaMereyRole.INSTRUCTOR);
        ZikirovaMereyUser student = createUser("student", "student@zm.kz", "student123", "Alice Student", ZikirovaMereyRole.STUDENT);
        ZikirovaMereyUser student2 = createUser("student2", "student2@zm.kz", "student123", "Bob Learner", ZikirovaMereyRole.STUDENT);

        // ===== CATEGORIES =====
        ZikirovaMereyCategory backend = createCategory("Backend", "Server-side development");
        ZikirovaMereyCategory frontend = createCategory("Frontend", "Client-side and UI");
        ZikirovaMereyCategory devops = createCategory("DevOps", "CI/CD, Docker, Cloud");
        ZikirovaMereyCategory mobile = createCategory("Mobile", "iOS and Android");

        // ===== COURSES =====
        ZikirovaMereyCourse javaSpring = createCourse("Java Spring Boot Mastery",
                "Build production-grade backends with Spring Boot 3", 150.0, 40, backend, instructor);
        ZikirovaMereyCourse python = createCourse("Python for Backend",
                "FastAPI and Django essentials", 120.0, 35, backend, instructor);
        ZikirovaMereyCourse react = createCourse("React from Zero",
                "Modern React with hooks and TypeScript", 100.0, 30, frontend, instructor2);
        ZikirovaMereyCourse vue = createCourse("Vue.js Complete Guide",
                "Vue 3 Composition API", 95.0, 28, frontend, instructor2);
        ZikirovaMereyCourse docker = createCourse("Docker Deep Dive",
                "Containers, compose, healthchecks", 80.0, 20, devops, instructor);
        ZikirovaMereyCourse k8s = createCourse("Kubernetes Basics",
                "Pods, services, deployments", 130.0, 25, devops, instructor);
        ZikirovaMereyCourse swift = createCourse("Swift & SwiftUI",
                "iOS app development from scratch", 110.0, 32, mobile, instructor2);

        // ===== LESSONS for Java Spring =====
        createLesson(javaSpring, 1, "Spring Boot Setup", "Maven, dependencies, first app");
        createLesson(javaSpring, 2, "REST Controllers", "@RestController, @GetMapping, @PostMapping");
        createLesson(javaSpring, 3, "JPA & PostgreSQL", "Entities, repositories, relations");
        createLesson(javaSpring, 4, "Spring Security + JWT", "Authentication, authorization, tokens");
        createLesson(javaSpring, 5, "Docker Deployment", "Multistage Dockerfile, compose, healthcheck");

        // ===== LESSONS for React =====
        createLesson(react, 1, "JSX Basics", "What is JSX, how components render");
        createLesson(react, 2, "Hooks", "useState, useEffect, useContext");
        createLesson(react, 3, "Routing", "react-router-dom v6");

        // ===== LESSONS for Docker =====
        createLesson(docker, 1, "What is a Container", "Docker vs VM");
        createLesson(docker, 2, "Dockerfile", "FROM, RUN, COPY, CMD");
        createLesson(docker, 3, "Docker Compose", "Multi-container orchestration");

        // ===== ENROLLMENTS =====
        createEnrollment(student, javaSpring, 75);
        createEnrollment(student, react, 30);
        createEnrollment(student, docker, 100);
        createEnrollment(student2, javaSpring, 10);
        createEnrollment(student2, swift, 50);

        log.info("[SEEDER] Done. Users={}, Categories={}, Courses={}, Lessons={}, Enrollments={}",
                userRepo.count(), categoryRepo.count(), courseRepo.count(),
                lessonRepo.count(), enrollmentRepo.count());
        log.info("[SEEDER] Login credentials:");
        log.info("[SEEDER]   admin      / admin123");
        log.info("[SEEDER]   instructor / instr123");
        log.info("[SEEDER]   student    / student123");
    }

    private ZikirovaMereyUser createUser(String username, String email, String password, String fullName, ZikirovaMereyRole role) {
        ZikirovaMereyUser u = new ZikirovaMereyUser();
        u.setUsername(username);
        u.setEmail(email);
        u.setPassword(passwordEncoder.encode(password));
        u.setFullName(fullName);
        u.setRole(role);
        return userRepo.save(u);
    }

    private ZikirovaMereyCategory createCategory(String name, String description) {
        ZikirovaMereyCategory c = new ZikirovaMereyCategory();
        c.setName(name);
        c.setDescription(description);
        return categoryRepo.save(c);
    }

    private ZikirovaMereyCourse createCourse(String title, String description, Double price,
                                             Integer hours, ZikirovaMereyCategory category,
                                             ZikirovaMereyUser instructor) {
        ZikirovaMereyCourse c = new ZikirovaMereyCourse();
        c.setTitle(title);
        c.setDescription(description);
        c.setPrice(price);
        c.setDurationHours(hours);
        c.setCategory(category);
        c.setInstructor(instructor);
        return courseRepo.save(c);
    }

    private void createLesson(ZikirovaMereyCourse course, int order, String title, String content) {
        ZikirovaMereyLesson l = new ZikirovaMereyLesson();
        l.setTitle(title);
        l.setContent(content);
        l.setOrderIndex(order);
        l.setCourse(course);
        lessonRepo.save(l);
    }

    private void createEnrollment(ZikirovaMereyUser student, ZikirovaMereyCourse course, int progress) {
        ZikirovaMereyEnrollment e = new ZikirovaMereyEnrollment();
        e.setStudent(student);
        e.setCourse(course);
        e.setProgressPercent(progress);
        enrollmentRepo.save(e);
    }
}
