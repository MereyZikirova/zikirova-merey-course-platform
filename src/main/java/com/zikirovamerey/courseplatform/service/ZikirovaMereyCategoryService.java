package com.zikirovamerey.courseplatform.service;

import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.CategoryDto;
import com.zikirovamerey.courseplatform.model.ZikirovaMereyCategory;
import com.zikirovamerey.courseplatform.repository.ZikirovaMereyCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZikirovaMereyCategoryService {

    private final ZikirovaMereyCategoryRepository repository;

    public ZikirovaMereyCategoryService(ZikirovaMereyCategoryRepository repository) {
        this.repository = repository;
    }

    private CategoryDto toDto(ZikirovaMereyCategory c) {
        return new CategoryDto(c.getId(), c.getName(), c.getDescription());
    }

    public List<CategoryDto> findAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    public CategoryDto findById(Long id) {
        return toDto(repository.findById(id).orElseThrow(() -> new RuntimeException("Category not found")));
    }

    public CategoryDto create(CategoryDto dto) {
        ZikirovaMereyCategory c = new ZikirovaMereyCategory();
        c.setName(dto.name());
        c.setDescription(dto.description());
        return toDto(repository.save(c));
    }

    public CategoryDto update(Long id, CategoryDto dto) {
        ZikirovaMereyCategory c = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));
        c.setName(dto.name());
        c.setDescription(dto.description());
        return toDto(repository.save(c));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
