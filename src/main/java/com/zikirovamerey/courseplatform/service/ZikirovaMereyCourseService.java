package com.zikirovamerey.courseplatform.service;

import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.CourseDto;
import com.zikirovamerey.courseplatform.model.ZikirovaMereyCategory;
import com.zikirovamerey.courseplatform.model.ZikirovaMereyCourse;
import com.zikirovamerey.courseplatform.model.ZikirovaMereyUser;
import com.zikirovamerey.courseplatform.repository.ZikirovaMereyCategoryRepository;
import com.zikirovamerey.courseplatform.repository.ZikirovaMereyCourseRepository;
import com.zikirovamerey.courseplatform.repository.ZikirovaMereyUserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ZikirovaMereyCourseService {

    private static final Logger log = LoggerFactory.getLogger(ZikirovaMereyCourseService.class);

    private final ZikirovaMereyCourseRepository courseRepo;
    private final ZikirovaMereyCategoryRepository categoryRepo;
    private final ZikirovaMereyUserRepository userRepo;

    public ZikirovaMereyCourseService(ZikirovaMereyCourseRepository courseRepo,
                                      ZikirovaMereyCategoryRepository categoryRepo,
                                      ZikirovaMereyUserRepository userRepo) {
        this.courseRepo = courseRepo;
        this.categoryRepo = categoryRepo;
        this.userRepo = userRepo;
    }

    private CourseDto toDto(ZikirovaMereyCourse c) {
        return new CourseDto(
                c.getId(),
                c.getTitle(),
                c.getDescription(),
                c.getPrice(),
                c.getDurationHours(),
                c.getCategory() != null ? c.getCategory().getId() : null,
                c.getCategory() != null ? c.getCategory().getName() : null,
                c.getInstructor() != null ? c.getInstructor().getUsername() : null,
                c.getCoverFileName()
        );
    }

    /** Поиск курсов с пагинацией, фильтром и сортировкой */
    public Page<CourseDto> search(String search, Long categoryId, int page, int size, String sortBy, String dir) {
        Sort sort = "desc".equalsIgnoreCase(dir) ? Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        String safeSearch = search == null ? "" : search;
        return courseRepo.search(safeSearch, categoryId, PageRequest.of(page, size, sort)).map(this::toDto);
    }

    public CourseDto findById(Long id) {
        return toDto(getEntity(id));
    }

    public CourseDto create(CourseDto dto, String instructorUsername) {
        ZikirovaMereyUser instructor = userRepo.findByUsername(instructorUsername)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));
        ZikirovaMereyCourse c = new ZikirovaMereyCourse();
        c.setTitle(dto.title());
        c.setDescription(dto.description());
        c.setPrice(dto.price());
        c.setDurationHours(dto.durationHours());
        c.setInstructor(instructor);
        if (dto.categoryId() != null) {
            ZikirovaMereyCategory cat = categoryRepo.findById(dto.categoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            c.setCategory(cat);
        }
        ZikirovaMereyCourse saved = courseRepo.save(c);
        log.info("Course created id={} by {}", saved.getId(), instructorUsername);
        return toDto(saved);
    }

    public CourseDto update(Long id, CourseDto dto) {
        ZikirovaMereyCourse c = getEntity(id);
        c.setTitle(dto.title());
        c.setDescription(dto.description());
        c.setPrice(dto.price());
        c.setDurationHours(dto.durationHours());
        if (dto.categoryId() != null) {
            c.setCategory(categoryRepo.findById(dto.categoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found")));
        }
        return toDto(courseRepo.save(c));
    }

    public void delete(Long id) {
        courseRepo.deleteById(id);
        log.info("Course deleted id={}", id);
    }

    public void attachCover(Long id, String fileName) {
        ZikirovaMereyCourse c = getEntity(id);
        c.setCoverFileName(fileName);
        courseRepo.save(c);
    }

    private ZikirovaMereyCourse getEntity(Long id) {
        return courseRepo.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
    }
}
