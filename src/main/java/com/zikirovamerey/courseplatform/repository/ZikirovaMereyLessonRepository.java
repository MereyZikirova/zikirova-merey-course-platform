package com.zikirovamerey.courseplatform.repository;

import com.zikirovamerey.courseplatform.model.ZikirovaMereyLesson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ZikirovaMereyLessonRepository extends JpaRepository<ZikirovaMereyLesson, Long> {
    List<ZikirovaMereyLesson> findByCourseId(Long courseId);
}
