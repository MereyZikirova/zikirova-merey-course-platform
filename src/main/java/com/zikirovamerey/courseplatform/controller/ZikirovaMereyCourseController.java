package com.zikirovamerey.courseplatform.controller;

import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.CourseDto;
import com.zikirovamerey.courseplatform.model.ZikirovaMereyUser;
import com.zikirovamerey.courseplatform.service.ZikirovaMereyCourseService;
import com.zikirovamerey.courseplatform.service.ZikirovaMereyFileService;
import com.zikirovamerey.courseplatform.service.ZikirovaMereyNotificationService;
import jakarta.validation.Valid;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/courses")
public class ZikirovaMereyCourseController {

    private final ZikirovaMereyCourseService courseService;
    private final ZikirovaMereyFileService fileService;
    private final ZikirovaMereyNotificationService notificationService;

    public ZikirovaMereyCourseController(ZikirovaMereyCourseService courseService,
                                         ZikirovaMereyFileService fileService,
                                         ZikirovaMereyNotificationService notificationService) {
        this.courseService = courseService;
        this.fileService = fileService;
        this.notificationService = notificationService;
    }

    /** Поиск курсов с пагинацией, фильтром, сортировкой */
    @GetMapping
    public Page<CourseDto> search(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir) {
        return courseService.search(search, categoryId, page, size, sortBy, sortDir);
    }

    @GetMapping("/{id}")
    public CourseDto findById(@PathVariable Long id) {
        return courseService.findById(id);
    }

    @PostMapping
    public CourseDto create(@Valid @RequestBody CourseDto dto,
                            @AuthenticationPrincipal ZikirovaMereyUser user) {
        return courseService.create(dto, user.getUsername());
    }

    @PutMapping("/{id}")
    public CourseDto update(@PathVariable Long id, @Valid @RequestBody CourseDto dto) {
        return courseService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        courseService.delete(id);
    }

    /** Загрузить файл обложки */
    @PostMapping(value = "/{id}/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public String upload(@PathVariable Long id,
                         @RequestPart("file") MultipartFile file) {
        String name = fileService.store(file);
        courseService.attachCover(id, name);
        return name;
    }

    /** Скачать файл */
    @GetMapping("/files/{fileName}")
    public ResponseEntity<Resource> download(@PathVariable String fileName) {
        Resource r = fileService.load(fileName);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + r.getFilename() + "\"")
                .body(r);
    }

    /** Асинхронная генерация отчёта */
    @GetMapping("/{id}/report")
    public CompletableFuture<String> report(@PathVariable Long id) {
        return notificationService.generateReportAsync(id);
    }
}
