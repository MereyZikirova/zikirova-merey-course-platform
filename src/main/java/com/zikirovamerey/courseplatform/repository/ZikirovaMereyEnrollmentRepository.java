package com.zikirovamerey.courseplatform.repository;

import com.zikirovamerey.courseplatform.model.ZikirovaMereyEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ZikirovaMereyEnrollmentRepository extends JpaRepository<ZikirovaMereyEnrollment, Long> {
    List<ZikirovaMereyEnrollment> findByStudentId(Long studentId);
    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);
}
