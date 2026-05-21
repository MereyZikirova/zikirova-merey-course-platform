package com.zikirovamerey.courseplatform.controller;

import com.zikirovamerey.courseplatform.dto.ZikirovaMereyDtos.EnrollmentDto;
import com.zikirovamerey.courseplatform.model.ZikirovaMereyUser;
import com.zikirovamerey.courseplatform.service.ZikirovaMereyEnrollmentService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class ZikirovaMereyEnrollmentController {

    private final ZikirovaMereyEnrollmentService service;

    public ZikirovaMereyEnrollmentController(ZikirovaMereyEnrollmentService service) {
        this.service = service;
    }

    @PostMapping("/{courseId}")
    public EnrollmentDto enroll(@PathVariable Long courseId,
                                @AuthenticationPrincipal ZikirovaMereyUser user) {
        return service.enroll(courseId, user.getUsername());
    }

    @GetMapping("/my")
    public List<EnrollmentDto> my(@AuthenticationPrincipal ZikirovaMereyUser user) {
        return service.myEnrollments(user.getUsername());
    }

    @PutMapping("/{id}/progress")
    public EnrollmentDto updateProgress(@PathVariable Long id, @RequestParam Integer percent) {
        return service.updateProgress(id, percent);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
