package com.zikirovamerey.courseplatform.service;

import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.LessonDto;
import com.zikirovamerey.courseplatform.model.ZikirovaMereyCourse;
import com.zikirovamerey.courseplatform.model.ZikirovaMereyLesson;
import com.zikirovamerey.courseplatform.repository.ZikirovaMereyCourseRepository;
import com.zikirovamerey.courseplatform.repository.ZikirovaMereyLessonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZikirovaMereyLessonService {

    private final ZikirovaMereyLessonRepository lessonRepo;
    private final ZikirovaMereyCourseRepository courseRepo;

    public ZikirovaMereyLessonService(ZikirovaMereyLessonRepository lessonRepo,
                                      ZikirovaMereyCourseRepository courseRepo) {
        this.lessonRepo = lessonRepo;
        this.courseRepo = courseRepo;
    }

    private LessonDto toDto(ZikirovaMereyLesson l) {
        return new LessonDto(l.getId(), l.getTitle(), l.getContent(),
                l.getOrderIndex(), l.getCourse().getId());
    }

    public List<LessonDto> findByCourse(Long courseId) {
        return lessonRepo.findByCourseId(courseId).stream().map(this::toDto).toList();
    }

    public LessonDto create(LessonDto dto) {
        ZikirovaMereyCourse course = courseRepo.findById(dto.courseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));
        ZikirovaMereyLesson l = new ZikirovaMereyLesson();
        l.setTitle(dto.title());
        l.setContent(dto.content());
        l.setOrderIndex(dto.orderIndex());
        l.setCourse(course);
        return toDto(lessonRepo.save(l));
    }

    public LessonDto update(Long id, LessonDto dto) {
        ZikirovaMereyLesson l = lessonRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Lesson not found"));
        l.setTitle(dto.title());
        l.setContent(dto.content());
        l.setOrderIndex(dto.orderIndex());
        return toDto(lessonRepo.save(l));
    }

    public void delete(Long id) {
        lessonRepo.deleteById(id);
    }
}
