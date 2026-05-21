package com.zikirovamerey.courseplatform.controller;

import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.CategoryDto;
import com.zikirovamerey.courseplatform.service.ZikirovaMereyCategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class ZikirovaMereyCategoryController {

    private final ZikirovaMereyCategoryService service;

    public ZikirovaMereyCategoryController(ZikirovaMereyCategoryService service) {
        this.service = service;
    }

    @GetMapping
    public List<CategoryDto> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public CategoryDto findById(@PathVariable Long id) {
        return service.findById(id);
    }

    @PostMapping
    public CategoryDto create(@Valid @RequestBody CategoryDto dto) {
        return service.create(dto);
    }

    @PutMapping("/{id}")
    public CategoryDto update(@PathVariable Long id, @Valid @RequestBody CategoryDto dto) {
        return service.update(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
