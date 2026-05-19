package com.zikirovamerey.courseplatform.dto;

import com.zikirovamerey.courseplatform.model.ZikirovaMereyRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/**
 * All DTOs grouped in one file for simplicity.
 * DTO (Data Transfer Object) = объект для передачи данных между клиентом и сервером.
 * Записи (records) — короткая запись неизменяемого класса с геттерами.
 */
public class ZikirovaMereyDtos {

    public record RegisterRequest(
            @NotBlank @Size(min = 3, max = 50) String username,
            @NotBlank @Email String email,
            @NotBlank @Size(min = 6) String password,
            String fullName,
            ZikirovaMereyRole role
    ) {}

    public record LoginRequest(
            @NotBlank String username,
            @NotBlank String password
    ) {}

    public record AuthResponse(String token, String username, ZikirovaMereyRole role) {}

    public record CategoryDto(Long id, @NotBlank String name, String description) {}

    public record CourseDto(
            Long id,
            @NotBlank String title,
            String description,
            Double price,
            Integer durationHours,
            Long categoryId,
            String categoryName,
            String instructorName,
            String coverFileName
    ) {}

    public record LessonDto(
            Long id,
            @NotBlank String title,
            String content,
            Integer orderIndex,
            @NotNull Long courseId
    ) {}

    public record EnrollmentDto(
            Long id,
            Long studentId,
            String studentUsername,
            Long courseId,
            String courseTitle,
            Integer progressPercent
    ) {}
}
