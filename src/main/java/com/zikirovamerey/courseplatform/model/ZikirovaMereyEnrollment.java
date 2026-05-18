package com.zikirovamerey.courseplatform.model;

import jakarta.persistence.*;

@Entity
@Table(name = "zm_enrollments")
public class ZikirovaMereyEnrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private ZikirovaMereyUser student;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private ZikirovaMereyCourse course;

    private Integer progressPercent = 0;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public ZikirovaMereyUser getStudent() { return student; }
    public void setStudent(ZikirovaMereyUser student) { this.student = student; }

    public ZikirovaMereyCourse getCourse() { return course; }
    public void setCourse(ZikirovaMereyCourse course) { this.course = course; }

    public Integer getProgressPercent() { return progressPercent; }
    public void setProgressPercent(Integer progressPercent) { this.progressPercent = progressPercent; }
}
