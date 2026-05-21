package com.zikirovamerey.courseplatform.service;

import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.EnrollmentDto;
import com.zikirovamerey.courseplatform.model.ZikirovaMereyCourse;
import com.zikirovamerey.courseplatform.model.ZikirovaMereyEnrollment;
import com.zikirovamerey.courseplatform.model.ZikirovaMereyUser;
import com.zikirovamerey.courseplatform.repository.ZikirovaMereyCourseRepository;
import com.zikirovamerey.courseplatform.repository.ZikirovaMereyEnrollmentRepository;
import com.zikirovamerey.courseplatform.repository.ZikirovaMereyUserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZikirovaMereyEnrollmentService {

    private static final Logger log = LoggerFactory.getLogger(ZikirovaMereyEnrollmentService.class);

    private final ZikirovaMereyEnrollmentRepository enrollRepo;
    private final ZikirovaMereyUserRepository userRepo;
    private final ZikirovaMereyCourseRepository courseRepo;
    private final ZikirovaMereyNotificationService notificationService;

    public ZikirovaMereyEnrollmentService(ZikirovaMereyEnrollmentRepository enrollRepo,
                                          ZikirovaMereyUserRepository userRepo,
                                          ZikirovaMereyCourseRepository courseRepo,
                                          ZikirovaMereyNotificationService notificationService) {
        this.enrollRepo = enrollRepo;
        this.userRepo = userRepo;
        this.courseRepo = courseRepo;
        this.notificationService = notificationService;
    }

    private EnrollmentDto toDto(ZikirovaMereyEnrollment e) {
        return new EnrollmentDto(
                e.getId(),
                e.getStudent().getId(),
                e.getStudent().getUsername(),
                e.getCourse().getId(),
                e.getCourse().getTitle(),
                e.getProgressPercent()
        );
    }

    public EnrollmentDto enroll(Long courseId, String username) {
        ZikirovaMereyUser student = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        ZikirovaMereyCourse course = courseRepo.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        if (enrollRepo.existsByStudentIdAndCourseId(student.getId(), course.getId())) {
            throw new RuntimeException("Already enrolled");
        }
        ZikirovaMereyEnrollment e = new ZikirovaMereyEnrollment();
        e.setStudent(student);
        e.setCourse(course);
        e.setProgressPercent(0);
        ZikirovaMereyEnrollment saved = enrollRepo.save(e);
        log.info("Enrolled student={} course={}", username, courseId);

        // асинхронно отправляем email
        notificationService.sendEnrollmentEmailAsync(student.getEmail(), course.getTitle());

        return toDto(saved);
    }

    public List<EnrollmentDto> myEnrollments(String username) {
        ZikirovaMereyUser u = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return enrollRepo.findByStudentId(u.getId()).stream().map(this::toDto).toList();
    }

    public EnrollmentDto updateProgress(Long id, Integer percent) {
        if (percent < 0 || percent > 100) {
            throw new RuntimeException("Progress must be 0..100");
        }
        ZikirovaMereyEnrollment e = enrollRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        e.setProgressPercent(percent);
        return toDto(enrollRepo.save(e));
    }

    public void delete(Long id) {
        enrollRepo.deleteById(id);
    }
}
