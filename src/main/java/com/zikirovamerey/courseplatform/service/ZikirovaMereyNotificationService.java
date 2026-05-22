package com.zikirovamerey.courseplatform.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

/**
 * Асинхронные процессы.
 * @Async — Spring выполнит метод в отдельном потоке.
 * CompletableFuture — обертка для асинхронного результата.
 */
@Service
public class ZikirovaMereyNotificationService {

    private static final Logger log = LoggerFactory.getLogger(ZikirovaMereyNotificationService.class);

    /** Async #1: отправка email при записи на курс */
    @Async
    public void sendEnrollmentEmailAsync(String email, String courseTitle) {
        try {
            log.info("[ASYNC] Sending email to {} for course '{}'", email, courseTitle);
            Thread.sleep(500);
            log.info("[ASYNC] Email sent to {}", email);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /** Async #2: генерация отчёта по курсу */
    @Async
    public CompletableFuture<String> generateReportAsync(Long courseId) {
        log.info("[ASYNC] Generating report for course {}", courseId);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        String report = "Report for course " + courseId + " (generated " + System.currentTimeMillis() + ")";
        return CompletableFuture.completedFuture(report);
    }

    /** Async #3: приветственное email при регистрации */
    @Async
    public CompletableFuture<Boolean> sendWelcomeEmailAsync(String email, String username) {
        log.info("[ASYNC] Sending welcome email to {} ({})", email, username);
        try {
            Thread.sleep(700);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return CompletableFuture.completedFuture(false);
        }
        log.info("[ASYNC] Welcome email delivered to {}", email);
        return CompletableFuture.completedFuture(true);
    }
}
