package com.zikirovamerey.courseplatform.controller;

import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.LessonDto;
import com.zikirovamerey.courseplatform.service.ZikirovaMereyLessonService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
public class ZikirovaMereyLessonController {

    private final ZikirovaMereyLessonService service;

    public ZikirovaMereyLessonController(ZikirovaMereyLessonService service) {
        this.service = service;
    }

    @GetMapping
    public List<LessonDto> findByCourse(@RequestParam Long courseId) {
        return service.findByCourse(courseId);
    }

    @PostMapping
    public LessonDto create(@Valid @RequestBody LessonDto dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public LessonDto update(@PathVariable Long id, @Valid @RequestBody LessonDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
